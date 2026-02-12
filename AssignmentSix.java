/* 1️. Print square of numbers from 10 to 1
➤ Using for loop

for(int i = 10; i >= 1; i--) {
    System.out.println(i * i);
}

➤ Using while loop

int i = 10;
while(i >= 1) {
    System.out.println(i * i);
    i--;
}

➤ Using do-while loop

int i = 10;
do {
    System.out.println(i * i);
    i--;
} while(i >= 1);





2️. Multiplication Table

Scanner sc = new Scanner(System.in);
int num = sc.nextInt();

for(int i = 1; i <= 10; i++) {
    System.out.println(num + " x " + i + " = " + (num * i));
}





3️. Even numbers between 1 and 100

for(int i = 1; i <= 100; i++) {
    if(i % 2 == 0)
        System.out.println(i);
}





4️. Sum of even numbers (1–50)

int sum = 0;
for(int i = 1; i <= 50; i++) {
    if(i % 2 == 0)
        sum += i;
}
System.out.println("Sum = " + sum);





5️. Product of first 10 natural numbers

int product = 1;
for(int i = 1; i <= 10; i++) {
    product *= i;
}
System.out.println(product);






6️. Print digits one by one

int num = 456;
String str = String.valueOf(num);

for(int i = 0; i < str.length(); i++) {
    System.out.print(str.charAt(i) + " ");
}





7️. Count numbers divisible by 2 and 3 (1–50)

int count = 0;
for(int i = 1; i <= 50; i++) {
    if(i % 2 == 0 && i % 3 == 0)
        count++;
}
System.out.println("Count = " + count);





8️. Numbers ending with 7 (1–500)

for(int i = 1; i <= 500; i++) {
    if(i % 10 == 7)
        System.out.println(i);
}






9️. Factorial of first 5 natural numbers

for(int i = 1; i <= 5; i++) {
    int fact = 1;
    for(int j = 1; j <= i; j++) {
        fact *= j;
    }
    System.out.println("Factorial of " + i + " = " + fact);
}






10. Largest digit in a number

int num = 186393;
int max = 0;

while(num > 0) {
    int digit = num % 10;
    if(digit > max)
        max = digit;
    num /= 10;
}
System.out.println("Largest digit = " + max);






1️1. Skip multiples of 10

for(int i = 1; i <= 100; i++) {
    if(i % 10 == 0)
        continue;
    System.out.println(i);
}






1️2. Same digit two-digit numbers

for(int i = 11; i <= 99; i += 11) {
    System.out.println(i);
}





1️3. Perfect squares (1–200)

for(int i = 1; i <= 200; i++) {
    int sqrt = (int)Math.sqrt(i);
    if(sqrt * sqrt == i)
        System.out.println(i);
}





1️4. Perfect cubes (1–200)

for(int i = 1; i <= 200; i++) {
    int c = (int)Math.cbrt(i);
    if(c * c * c == i)
        System.out.println(i);
}






1️5. Addition Table

int num = sc.nextInt();

for(int i = 1; i <= 10; i++) {
    System.out.println(num + " + " + i + " = " + (num + i));
}





1️6. Reverse a Number

int num = 12345;
int reverse = 0;

while(num > 0) {
    reverse = reverse * 10 + (num % 10);
    num /= 10;
}
System.out.println("Reverse = " + reverse);





1️7. Check Palindrome

int num = 121;
int original = num;
int reverse = 0;

while(num > 0) {
    reverse = reverse * 10 + (num % 10);
    num /= 10;
}

if(original == reverse)
    System.out.println("Palindrome");
else
    System.out.println("Not Palindrome");




1️8. Count Digits

int num = 98765;
int count = 0;

while(num > 0) {
    count++;
    num /= 10;
}
System.out.println(count + " digits");





1️9. Power of a Number

int a = 2, b = 7;
int result = 1;

for(int i = 1; i <= b; i++) {
    result *= a;
}
System.out.println("Result = " + result);



2️0. Check Prime

int num = 97;
boolean isPrime = true;

if(num <= 1)
    isPrime = false;

for(int i = 2; i <= num / 2; i++) {
    if(num % i == 0) {
        isPrime = false;
        break;
    }
}

if(isPrime)
    System.out.println("Prime");
else
    System.out.println("Not Prime");*/