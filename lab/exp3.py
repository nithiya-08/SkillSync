def is_happy_number(n):
    def sum_of_squares(num):
        return sum(int(digit) ** 2 for digit in str(num))

    seen_numbers = set()

    while n != 1 and n not in seen_numbers:
        seen_numbers.add(n)
        n = sum_of_squares(n)

    return n == 1

# Test the function
number = int(input("Enter a number: "))
if is_happy_number(number):
    print(f"{number} is a happy number.")
else:
    print(f"{number} is not a happy number.")
