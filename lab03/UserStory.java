public class UserStory extends Ticket {
    private UserStory[] dependencies;
    public UserStory(int id, String name, int estimate, UserStory... dependencies) {
        super(id, name, estimate);

        if (dependencies == null) {
            this.dependencies = new UserStory[0];
        } else {
            this.dependencies = dependencies.clone();
        }
    }
    @Override
    public void complete() {
        for (int i = 0; i < dependencies.length; i++) {
            if (dependencies[i] != null && !dependencies[i].isCompleted()) {
                return;
            }
        }
        super.complete();
    }
    public UserStory[] getDependencies() {
        return dependencies.clone();
    }
    @Override
    public String toString() {
        return "[US " + getId() + "] " + getName();
    }
}