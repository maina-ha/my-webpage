require 'gtk3'

app = Gtk::Application.new("com.ruby.cafe", :flags_none)

app.signal_connect("activate") do |application|
  window = Gtk::ApplicationWindow.new(application)
  window.set_title("Ruby Café Ordering System")
  window.set_default_size(400, 300)

  box = Gtk::Box.new(:vertical, 5)
  window.add(box)

  menu = {
    "Burger" => 5.0,
    "Pizza"  => 8.0,
    "Salad"  => 4.5,
    "Soda"   => 2.0
  }

  order = []

  menu.each do |item, price|
    button = Gtk::Button.new(label: "#{item} - $#{price}")
    button.signal_connect("clicked") do
      order << { name: item, price: price }
      dialog = Gtk::MessageDialog.new(window,
        :destroy_with_parent, :info, :close,
        "#{item} added to your order!")
      dialog.run
      dialog.destroy
    end
    box.pack_start(button, expand: false, fill: false, padding: 0)
  end

  checkout_button = Gtk::Button.new(label: "Checkout")
  checkout_button.signal_connect("clicked") do
    total = order.sum { |i| i[:price] }
    receipt = order.map { |i| "- #{i[:name]}: $#{i[:price]}" }.join("\n")
    dialog = Gtk::MessageDialog.new(window,
      :destroy_with_parent, :info, :close,
      "Your Order:\n#{receipt}\n\nTotal: $#{total}")
    dialog.run
    dialog.destroy
  end
  box.pack_start(checkout_button, expand: false, fill: false, padding: 0)

  window.show_all
end

app.run
