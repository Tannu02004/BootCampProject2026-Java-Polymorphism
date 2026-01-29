package MethodOverriding;



public class C_02_ChildClass extends C_01_ParentClass{
	public void show() {
		System.out.println("This is parent class show method");
	}
	public void disp() {
		System.out.println("This is parent class show method");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_02_ChildClass obj1 = new C_02_ChildClass();
		obj1.display();
		obj1.show();
		obj1.disp();
		C_01_ParentClass obj2 = new C_01_ParentClass();
		obj2.display();
		obj2.show();
		C_02_ChildClass obj3 = new C_02_ChildClass();
		obj3.display();
		obj3.show();
		

	}
	
	

}
