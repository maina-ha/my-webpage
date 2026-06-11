class Ticket
  attr_accessor :ticket_id, :event, :holder, :price

  def initialize(ticket_id, event, holder, price)
    @ticket_id = ticket_id
    @event = event
    @holder = holder
    @price = price
  end

  def display
    puts "Ticket ID: #{@ticket_id}"
    puts "Event: #{@event}"
    puts "Holder: #{@holder}"
    puts "Price: $#{@price}"
  end

  def discount(percent)
    @price -= @price * (percent / 100.0)
    puts "Discount applied! New price: $#{@price}"
  end
end

# --- Using the class ---
ticket1 = Ticket.new("B456", "Football Match", "Collins", 100.0)

# Calling methods on the object
ticket1.display        # Calls the display method
ticket1.discount(20)   # Calls the discount method with an argument
ticket1.display        # Shows updated price
