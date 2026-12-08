
class MyStack {

    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {
        q1.add(x);
    }

    public int pop() {
        int n = q1.size();

        while(n > 1) {
            q2.add(q1.poll());
            n--;
        }

        int a = q1.poll();

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;

        return a;
    }

    public int top() {
        int n = q1.size();

        while(n > 1) {
            q2.add(q1.poll());
            n--;
        }

        int a = q1.peek();
        q2.add(q1.poll());

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;

        return a;
    }

    public boolean empty() {
        return q1.isEmpty();
    }
}
