Class book
  def initialize(title,author,pages)
    @title=title
    @author=author
    @pages=pages
  end
  def details
    "Title:#{@title},Author:#{@author},Pages:#{@pages}"
  end
book1=Book.new("Things fall apart","chinua achebe",209)
book2=Book.new("The river and the source","margaret",300)
puts book1.details
puts book2.details