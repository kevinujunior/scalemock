public class ConsoleNotifier implements AvailabilityObserver {
    @Override
    public void onAvailable(Member member, String itemTitle) {
        System.out.println("Hi " + member.getName() + ", '" + itemTitle + "' is ready for you");
    }
}