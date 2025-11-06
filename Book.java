import java util.*;

class Book{
String title;
String author;
boolean isIssued;

Book(String title, String author)
{

 this.title = title;
 this.author = author;
 this.isIssued = false;
}

public String toString()
{
  