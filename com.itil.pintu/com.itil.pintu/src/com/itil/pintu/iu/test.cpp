class Animal {
    public:
    void eat();
    int age;
    private:
    int name;
}

void Animal::eat() {
    cout << "Animal eat" << endl;
}
int main() {
    Animal animal;
    animal.eat();
    return 0;
}

