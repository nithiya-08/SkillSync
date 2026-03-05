class Parser:
    def __init__(self, s):
        self.s = s.replace(" ", "")  # Remove spaces
        self.pos = 0
    
    def parse(self):
        result = self.expression()
        if self.pos != len(self.s):
            raise ValueError("Invalid expression")
        return result
    
    def consume(self, expected):
        if self.pos < len(self.s) and self.s[self.pos] == expected:
            self.pos += 1
        else:
            raise ValueError(f"Expected {expected}")
    
    def number(self):
        start = self.pos
        while self.pos < len(self.s) and self.s[self.pos].isdigit():
            self.pos += 1
        if start == self.pos:
            raise ValueError("Expected number")
        return int(self.s[start:self.pos])
    
    def factor(self):
        if self.s[self.pos] == '(':
            self.consume('(')
            result = self.expression()
            self.consume(')')
            return result
        elif self.s[self.pos] == '-':
            self.consume('-')
            return -self.factor()
        return self.number()
    
    def term(self):
        result = self.factor()
        while self.pos < len(self.s) and self.s[self.pos] in '*/':
            op = self.s[self.pos]
            self.pos += 1
            right = self.factor()
            if op == '*':
                result *= right
            else:
                if right == 0:
                    raise ValueError("Division by zero")
                result /= right
        return result
    
    def expression(self):
        result = self.term()
        while self.pos < len(self.s) and self.s[self.pos] in '+-':
            op = self.s[self.pos]
            self.pos += 1
            right = self.term()
            if op == '+':
                result += right
            else:
                result -= right
        return result

# Usage
expr = input("Enter expression (e.g., 3+4*2-(5+1)): ")
try:
    parser = Parser(expr)
    print(f"Result: {parser.parse()}")
except ValueError as e:
    print(f"Error: {e}")
