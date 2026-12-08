import java.util.Locale;
import java.util.Scanner;

public class Practice04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        // 1
        {
            for (int i = 0; i < 7; i++) {
                System.out.println("Java - надійна та кросплатформна мова!");
            }
        }

        // 2
        {
            System.out.print("Введіть текст: ");
            String text = scanner.next();
            System.out.print("Введіть N: ");
            int n = scanner.nextInt();

            for (int i = 1; i <= n; i++) {
                System.out.println("[" + i + "] " + text);
            }
        }

        // 3
        {
            int balance = 0;
            for (int month = 1; month <= 12; month++) {
                balance += 500;
                System.out.println("Місяць " + month + ": " + balance + " грн");
            }
        }

        // 4
        {
            System.out.print("Введіть курс євро: ");
            double rate = scanner.nextDouble();

            for (int eur = 10; eur <= 100; eur += 10) {
                System.out.println(eur + " EUR = " + (eur * rate) + " грн");
            }
        }

        // 5
        {
            System.out.print("Введіть ширину рамки: ");
            int width = scanner.nextInt();

            for (int i = 0; i < width; i++) {
                System.out.print("=");
            }
            System.out.println();
        }

        // 6
        {
            int count = 10;
            while (count >= 1) {
                System.out.println(count);
                count--;
            }
            System.out.println("Поїхали! Ракета запущена!");
        }

        // 7
        {
            int sum = 0;
            System.out.println("Вводьте цілі числа (0 — вихід):");
            int num = scanner.nextInt();
            while (num != 0) {
                sum += num;
                num = scanner.nextInt();
            }
            System.out.println("Сума: " + sum);
        }

        // 8
        {
            System.out.print("Введіть M: ");
            int m = scanner.nextInt();
            int power = 1;

            while (power <= m) {
                System.out.println(power);
                power *= 2;
            }
        }

        // 9
        {
            int n = 7425;
            int temp = n;
            int digitsCount = 0;
            int digitsSum = 0;

            while (temp > 0) {
                digitsSum += temp % 10;
                digitsCount++;
                temp /= 10;
            }
            System.out.println("Кількість цифр: " + digitsCount + ", сума цифр: " + digitsSum);
        }

        // 10
        {
            int n = 12345;
            int reversed = 0;

            while (n > 0) {
                reversed = reversed * 10 + (n % 10);
                n /= 10;
            }
            System.out.println(reversed);
        }

        // 11
        {
            System.out.print("Введіть початковий внесок S: ");
            double s = scanner.nextDouble();
            System.out.print("Введіть річну ставку P (%): ");
            double p = scanner.nextDouble();

            double target = s * 2;
            int years = 0;
            while (s < target) {
                s += s * (p / 100.0);
                years++;
            }
            System.out.println("Років до подвоєння: " + years);
        }

        // 12
        {
            System.out.print("Введіть N (> 1): ");
            int n = scanner.nextInt();
            int divisor = 2;

            while (n % divisor != 0) {
                divisor++;
            }
            System.out.println("Найменший дільник: " + divisor);
        }

        // 13
        {
            int secret = (int) (Math.random() * 100) + 1;
            int attempts = 0;
            int guess = -1;

            System.out.println("Вгадайте число від 1 до 100:");
            while (guess != secret) {
                guess = scanner.nextInt();
                attempts++;
                if (guess < secret) {
                    System.out.println("Більше!");
                } else if (guess > secret) {
                    System.out.println("Менше!");
                }
            }
            System.out.println("Вгадали! Кількість спроб: " + attempts);
        }

        // 14
        {
            int choice;
            do {
                System.out.println("1. Розпочати нову гру");
                System.out.println("2. Завантажити збереження");
                System.out.println("3. Налаштування");
                System.out.println("0. Вихід");
                choice = scanner.nextInt();

                if (choice == 1) {
                    System.out.println("Запуск нової гри...");
                } else if (choice == 2) {
                    System.out.println("Завантаження збереження...");
                } else if (choice == 3) {
                    System.out.println("Відкрито налаштування...");
                }
            } while (choice != 0);
        }

        // 15
        {
            int age;
            do {
                System.out.print("Введіть вік (1..120): ");
                age = scanner.nextInt();
            } while (age < 1 || age > 120);

            System.out.println("Вік підтверджено: " + age);
        }

        // 16
        {
            final int CORRECT_PIN = 1234;
            int attempts = 0;
            boolean unlocked = false;

            do {
                System.out.print("Введіть PIN-код: ");
                int pin = scanner.nextInt();
                attempts++;
                if (pin == CORRECT_PIN) {
                    unlocked = true;
                    break;
                }
            } while (attempts < 3);

            if (unlocked) {
                System.out.println("Доступ надано");
            } else {
                System.out.println("Карту заблоковано!");
            }
        }

        // 17
        {
            char answer;
            do {
                System.out.println("Виконано математичне обчислення.");
                System.out.print("Бажаєте продовжити? (y/n): ");
                answer = scanner.next().charAt(0);
            } while (answer == 'y');
        }

        // 18
        {
            int d1;
            int d2;
            int tries = 0;

            do {
                d1 = (int) (Math.random() * 6) + 1;
                d2 = (int) (Math.random() * 6) + 1;
                tries++;
                System.out.println("Спроба " + tries + ": " + d1 + " і " + d2);
            } while (d1 != d2);

            System.out.println("Випав дубль за кількість спроб: " + tries);
        }

        // 19
        {
            System.out.print("Введіть чисельник: ");
            int numerator = scanner.nextInt();
            int denominator;

            do {
                System.out.print("Введіть знаменник (не 0): ");
                denominator = scanner.nextInt();
            } while (denominator == 0);

            System.out.println("Результат: " + ((double) numerator / denominator));
        }

        // 20
        {
            int score;
            int sum = 0;
            int count = 0;

            while (true) {
                do {
                    System.out.print("Введіть бал (0..100 або < 0 для завершення): ");
                    score = scanner.nextInt();
                } while (score > 100);

                if (score < 0) {
                    break;
                }
                sum += score;
                count++;
            }

            if (count > 0) {
                System.out.println("Середній бал: " + ((double) sum / count));
            }
        }

        // 21
        {
            System.out.print("Введіть A: ");
            int a = scanner.nextInt();
            System.out.print("Введіть B: ");
            int b = scanner.nextInt();

            for (int i = a; i <= b; i++) {
                if (i % 2 == 0) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }

        // 22
        {
            System.out.print("Введіть N (0..20): ");
            int n = scanner.nextInt();
            long factorial = 1L;

            for (int i = 2; i <= n; i++) {
                factorial *= i;
            }
            System.out.println(n + "! = " + factorial);
        }

        // 23
        {
            System.out.printf("%-8s | %-8s | %-8s%n", "Число", "Квадрат", "Куб");
            for (int i = 1; i <= 10; i++) {
                System.out.printf("%-8d | %-8d | %-8d%n", i, i * i, i * i * i);
            }
        }

        // 24
        {
            for (int i = 1; i <= 50; i++) {
                if (i % 3 == 0 || i % 5 == 0) {
                    continue;
                }
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // 25
        {
            for (int i = 100; i <= 200; i++) {
                if (i % 13 == 0 && i % 7 == 0) {
                    System.out.println("Перше кратне 13 і 7: " + i);
                    break;
                }
            }
        }

        // 26
        {
            for (char c = 'A'; c <= 'Z'; c++) {
                System.out.println(c + " -> " + (int) c);
            }
        }

        // 27
        {
            System.out.print("Введіть N: ");
            int n = scanner.nextInt();
            int sum = 0;

            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) {
                    sum -= i;
                } else {
                    sum += i;
                }
            }
            System.out.println("Сума ряду: " + sum);
        }

        // 28
        {
            System.out.print("Введіть a1: ");
            int a1 = scanner.nextInt();
            System.out.print("Введіть d: ");
            int d = scanner.nextInt();
            System.out.print("Введіть n: ");
            int n = scanner.nextInt();

            int current = a1;
            int sum = 0;
            for (int i = 0; i < n; i++) {
                System.out.print(current + " ");
                sum += current;
                current += d;
            }
            System.out.println("\nСума прогресії: " + sum);
        }

        // 29
        {
            byte b = 125;
            for (int i = 0; i < 6; i++) {
                b = (byte) (b + 1);
                System.out.println(b);
            }
        }

        // 30
        {
            System.out.print("Скільки чисел ввести (N): ");
            int n = scanner.nextInt();
            int sum = 0;

            for (int i = 0; i < n; i++) {
                sum += scanner.nextInt();
            }

            double exactAvg = (double) sum / n;
            double intDivAvg = sum / n;
            System.out.println("Точне середнє: " + exactAvg + ", без приведення: " + intDivAvg);
        }

        // 31
        {
            System.out.print("Введіть слово з 5 символів: ");
            String word = scanner.next();
            StringBuilder encrypted = new StringBuilder();

            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                encrypted.append((char) (ch + 1));
            }
            System.out.println(encrypted.toString());
        }

        // 32
        {
            double[] prices = {19.99, 45.50, 12.10, 99.95, 3.40};
            int wholeHryvnias = 0;
            double discardedCoins = 0.0;

            for (double price : prices) {
                int whole = (int) price;
                wholeHryvnias += whole;
                discardedCoins += (price - whole);
            }

            System.out.println("Сума цілих гривень: " + wholeHryvnias);
            System.out.printf("Сума відкинутих копійок: %.2f%n", discardedCoins);
        }

        // 33
        {
            for (int i = 1; i <= 50; i++) {
                int percent = (int) (((double) i / 50) * 100);
                System.out.println("Завантажено: " + percent + "%");
            }
        }

        // 34
        {
            long bigNumber = 3_000_000_000L;
            int narrowed = (int) bigNumber;
            System.out.println(narrowed);
        }

        // 35
        {
            for (double d = 0.0; d <= 1.0; d += 0.1) {
                System.out.println("double step: " + d);
            }

            for (int i = 0; i <= 10; i++) {
                double val = i / 10.0;
                System.out.println("int step: " + val);
            }
        }

        // 36
        {
            for (int row = 1; row <= 10; row++) {
                for (int col = 1; col <= 10; col++) {
                    System.out.printf("%4d", row * col);
                }
                System.out.println();
            }
        }

        // 37
        {
            System.out.print("Введіть висоту H: ");
            int h = scanner.nextInt();
            System.out.print("Введіть ширину W: ");
            int w = scanner.nextInt();

            for (int r = 0; r < h; r++) {
                for (int c = 0; c < w; c++) {
                    if (r == 0 || r == h - 1 || c == 0 || c == w - 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }
        }

        // 38
        {
            System.out.print("Введіть висоту трикутника N: ");
            int n = scanner.nextInt();

            for (int r = 1; r <= n; r++) {
                for (int c = 1; c <= r; c++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        // 39
        {
            System.out.print("Введіть N: ");
            int n = scanner.nextInt();

            for (int num = 2; num <= n; num++) {
                boolean isPrime = true;
                for (int div = 2; div * div <= num; div++) {
                    if (num % div == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.print(num + " ");
                }
            }
            System.out.println();
        }

        // 40
        {
            System.out.print("Введіть розмір дошки N: ");
            int n = scanner.nextInt();

            for (int r = 0; r < n; r++) {
                for (int c = 0; c < n; c++) {
                    if ((r + c) % 2 == 0) {
                        System.out.print("# ");
                    } else {
                        System.out.print("_ ");
                    }
                }
                System.out.println();
            }
        }

        scanner.close();
    }
}