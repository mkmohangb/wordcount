class TextPage extends Page {
  private String title;
  private String text;

  public TextPage(String title, String text) { this.title = title; this.text = text; }

  public String getTitle() { return title; }
  public String getText() { return text; }
}

