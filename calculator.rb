class ScientificCalculator
  def add(a, b)
    a + b
  end

  def subtract(a, b)
    a - b
  end

  def multiply(a, b)
    a * b
  end

  def divide(a, b)
    return "Error: Division by zero!" if b == 0
    a.to_f / b
  end

  def power(a, b)
    a ** b
  end

  def sqrt(a)
    Math.sqrt(a)
  end

  def sin(a)
    Math.sin(a)
  end

  def cos(a)
    Math.cos(a)
  end

  def tan(a)
    Math.tan(a)
  end
end

calc = ScientificCalculator.new

puts "Welcome to Ruby Scientific Calculator!"
puts "Choose operation: 
1) Add  
2) Subtract  
3) Multiply  
4) Divide  
5) Power  
6) Square Root  
7) Sine  
8) Cosine  
9) Tangent"

choice = gets.chomp.to_i

if choice.between?(1,5)
  puts "Enter first number:"
  num1 = gets.chomp.to_f
  puts "Enter second number:"
  num2 = gets.chomp.to_f
  result = case choice
           when 1 then calc.add(num1, num2)
           when 2 then calc.subtract(num1, num2)
           when 3 then calc.multiply(num1, num2)
           when 4 then calc.divide(num1, num2)
           when 5 then calc.power(num1, num2)
           end
elsif choice.between?(6,9)
  puts "Enter number (in radians for trig):"
  num = gets.chomp.to_f
  result = case choice
           when 6 then calc.sqrt(num)
           when 7 then calc.sin(num)
           when 8 then calc.cos(num)
           when 9 then calc.tan(num)
           end
else
  result = "Invalid choice!"
end

puts "Result: #{result}"
