import java.net.URI;
import java.net.URISyntaxException;
import java.util.Scanner;

// консольный сокращатель ссылок
void main() {
    Scanner sc = new Scanner(System.in);
    int linkCount = 0;
    long nextCode = 1;
    String[] urls = new String[100];
    String[] codes = new String[100];
    long[] clicks = new long[100];

    try {
        while (true) {
            printMenu();
            int choice = readInt(sc);
            if (choice == 1) {
                System.out.println("Введите ссылку:");
                String url = readUrl(sc);
                int existingIndex = findIndex(urls, linkCount, url);
                // повторную ссылку не добавляем
                if (existingIndex != -1) {
                    System.out.println("Ссылка уже есть. Код: " + codes[existingIndex]);
                } else if (linkCount < urls.length) {
                    urls[linkCount] = url;
                    String code = "a" + nextCode;
                    nextCode++;
                    codes[linkCount] = code;
                    linkCount++;
                    System.out.println("Код: " + code);
                } else {
                    System.out.println("Места больше нет");
                }
            } else if (choice == 2) {
                if (linkCount == 0) {
                    System.out.println("Ссылок пока нет");
                } else {
                    System.out.println("Введите код:");
                    String code = sc.next();
                    int index = findIndex(codes, linkCount, code);
                    if (index == -1) {
                        System.out.println("Код не найден");
                    } else {
                        // пока просто выводим ссылку, без браузера
                        clicks[index]++;
                        System.out.println(urls[index]);
                    }
                }
            } else if (choice == 3) {
                printStatistics(urls, codes, clicks, linkCount);
            } else if (choice == 4) {
                if (linkCount == 0) {
                    System.out.println("Ссылок пока нет");
                } else {
                    System.out.println("Введите часть адреса:");
                    String query = sc.next();
                    int matchCount = 0;
                    long matchedClicks = 0;
                    // поиск не меняет счетчики переходов
                    for (int i = 0; i < linkCount; i++) {
                        if (urls[i].contains(query)) {
                            matchCount++;
                            System.out.println(matchCount + ") " + codes[i] + " -> " + urls[i]
                                    + " (переходов: " + clicks[i] + ")");
                            matchedClicks += clicks[i];
                        }
                    }
                    if (matchCount == 0) {
                        System.out.println("Совпадений нет");
                    } else {
                        System.out.println("Найдено ссылок: " + matchCount);
                        System.out.println("Переходов по найденным ссылкам: " + matchedClicks);
                    }
                }
            } else if (choice == 5) {
                if (linkCount == 0) {
                    System.out.println("Ссылок пока нет");
                } else {
                    System.out.println("Введите код:");
                    String code = sc.next();
                    int index = findIndex(codes, linkCount, code);
                    if (index == -1) {
                        System.out.println("Код не найден");
                    } else {
                        // просмотр статистики не считается переходом
                        System.out.println("Ссылка: " + urls[index]);
                        System.out.println("Переходов: " + clicks[index]);
                    }
                }
            } else if (choice == 6) {
                if (linkCount == 0) {
                    System.out.println("Ссылок пока нет");
                } else {
                    System.out.println("Введите код:");
                    String code = sc.next();
                    int index = findIndex(codes, linkCount, code);
                    if (index == -1) {
                        System.out.println("Код не найден");
                    } else {
                        System.out.println("Текущая ссылка: " + urls[index]);
                        System.out.println("Введите новый адрес или 0 для отмены:");
                        String url = readUrl(sc, true);
                        if (url == null) {
                            System.out.println("Изменение отменено");
                            continue;
                        }
                        int existingIndex = findIndex(urls, linkCount, url);
                        if (existingIndex != -1 && existingIndex != index) {
                            System.out.println("Адрес уже сохранён с кодом: " + codes[existingIndex]);
                        } else {
                            // меняем только адрес, код и переходы оставляем
                            urls[index] = url;
                            System.out.println("Ссылка обновлена. Код: " + codes[index]);
                        }
                    }
                }
            } else if (choice == 7) {
                if (linkCount == 0) {
                    System.out.println("Ссылок пока нет");
                } else {
                    System.out.println("Введите код для удаления:");
                    String code = sc.next();
                    int index = findIndex(codes, linkCount, code);
                    if (index == -1) {
                        System.out.println("Код не найден");
                    } else {
                        // сдвигаем адреса, коды и переходы вместе
                        for (int i = index; i < linkCount - 1; i++) {
                            urls[i] = urls[i + 1];
                            codes[i] = codes[i + 1];
                            clicks[i] = clicks[i + 1];
                        }
                        linkCount--;
                        urls[linkCount] = null;
                        codes[linkCount] = null;
                        clicks[linkCount] = 0;
                        System.out.println("Ссылка удалена. Код: " + code);
                    }
                }
            } else if (choice == 8) {
                if (linkCount == 0) {
                    System.out.println("Ссылок пока нет");
                } else {
                    int count = 0;
                    // просмотр списка не увеличивает переходы
                    for (int i = 0; i < linkCount; i++) {
                        if (clicks[i] == 0) {
                            count++;
                            System.out.println(count + ") " + codes[i] + " -> " + urls[i]);
                        }
                    }
                    if (count == 0) {
                        System.out.println("По всем ссылкам уже были переходы");
                    } else {
                        System.out.println("Без переходов: " + count);
                    }
                }
            } else if (choice == 0) {
                break;
            } else {
                System.out.println("Неизвестная команда");
            }
        }
    } catch (java.util.NoSuchElementException e) {
        System.out.println("Ввод завершён. Ссылки хранятся только до закрытия программы.");
    }
}
// меню
void printMenu(){
    System.out.println();
    System.out.println("Сокращатель ссылок");
    System.out.println("1) Сократить ссылку");
    System.out.println("2) Открыть по коду");
    System.out.println("3) Общая статистика");
    System.out.println("4) Поиск ссылки");
    System.out.println("5) Статистика по коду");
    System.out.println("6) Изменить адрес по коду");
    System.out.println("7) Удалить ссылку по коду");
    System.out.println("8) Ссылки без переходов");
    System.out.println("0) Выход");
    System.out.print("Выберите команду: ");
}

// чтение целого числа
int readInt(Scanner sc){
    while (!sc.hasNextInt()) {
        if(!sc.hasNext()){
            throw new java.util.NoSuchElementException("Ввод завершён");
        }
        System.out.println("Это не целое число. Попробуйте ещё раз:");
        sc.next();
    }
    int number = sc.nextInt();
    return number;
}

// индекс первого совпадения
int findIndex(String[] values, int count, String target) {
    for (int i = 0; i < count; i++) {
        if (values[i].equals(target)) {
            return i;
        }
    }
    return -1;
}

// проверяем адрес перед добавлением
String readUrl(Scanner sc) {
    return readUrl(sc, false);
}

// отмена доступна только при редактировании
String readUrl(Scanner sc, boolean allowCancel) {
    while (true) {
        String url = sc.next();
        if (allowCancel && url.equals("0")) {
            return null;
        }
        try {
            URI address = new URI(url);
            String scheme = address.getScheme();
            boolean webAddress = "http".equalsIgnoreCase(scheme)
                    || "https".equalsIgnoreCase(scheme);
            int port = address.getPort();
            if (webAddress && address.getHost() != null
                    && address.getRawUserInfo() == null
                    && (port == -1 || port >= 1 && port <= 65535)) {
                return url;
            }
        } catch (URISyntaxException e) {
            // неверный адрес не сохраняем
        }
        System.out.println("Введите корректную ссылку с http:// или https:// без логина и пароля:");
    }
}

// общая статистика сохраненных ссылок
void printStatistics(String[] urls, String[] codes, long[] clicks, int linkCount) {
    System.out.println("Сохранено ссылок: " + linkCount + " из " + urls.length);
    System.out.println("Свободных мест: " + (urls.length - linkCount));
    if (linkCount == 0) {
        System.out.println("Ссылок пока нет");
    } else {
        long totalClicks = 0;
        int visitedCount = 0;
        int popularIndex = 0;
        for (int i = 0; i < linkCount; i++) {
            System.out.println((i + 1) + ") " + codes[i] + " -> "
                    + urls[i] + " (переходов: " + clicks[i] + ")");
            totalClicks += clicks[i];
            if (clicks[i] > 0) {
                visitedCount++;
            }
            if (clicks[i] > clicks[popularIndex]) {
                popularIndex = i;
            }
        }
        System.out.println("Ссылок с переходами: " + visitedCount);
        System.out.println("Ссылок без переходов: " + (linkCount - visitedCount));
        // при равенстве оставляем первую ссылку
        System.out.println("Всего переходов: " + totalClicks);
        double averageClicks = (double) totalClicks / linkCount;
        double usedPercent = 100.0 * visitedCount / linkCount;
        System.out.printf(java.util.Locale.ROOT, "В среднем переходов на ссылку: %.2f%n", averageClicks);
        System.out.printf(java.util.Locale.ROOT, "Доля ссылок с переходами: %.1f%%%n", usedPercent);
        if (totalClicks == 0) {
            System.out.println("Переходов пока нет");
        } else {
            System.out.println("Самая популярная: " + codes[popularIndex]
                    + " -> " + urls[popularIndex]);
        }
    }
}
