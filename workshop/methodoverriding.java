// MethodOverridingExample.java
//Same method name and parameters, but defined in different classes (parent & child).
class NewsPortal {
    public void displayTopNews() {
        System.out.println("Displaying general top news...");
    }
}

class SportsNews extends NewsPortal {
    @Override
    public void displayTopNews() {
        System.out.println("Displaying top sports news...");
    }
}

class TechNews extends NewsPortal {
    @Override
    public void displayTopNews() {
        System.out.println("Displaying top technology news...");
    }
}

public class methodoverriding {
    public static void main(String[] args) {
        NewsPortal general = new NewsPortal();
        NewsPortal sports = new SportsNews();
        NewsPortal tech = new TechNews();

        general.displayTopNews();
        sports.displayTopNews();
        tech.displayTopNews();
    }
}
