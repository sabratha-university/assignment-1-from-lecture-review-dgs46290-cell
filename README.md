        +------------------+
        |     Shape        | <<abstract>>
        +------------------+
        | - color:String   |
        +------------------+
        | + getArea():double
        | + getPerimeter():double
        | + getColor():String
        +------------------+

                ▲
                │ (inherits)
                │
        +------------------+
        |     Circle       |
        +------------------+
        | - radius:double  |
        | - x:double       |
        | - y:double       |
        +------------------+
        | + getArea()      |
        | + getPerimeter() |
        | + move()         |
        | + resize()       |
        +------------------+
           ▲           ▲
           │implements │implements
           │           │
   +-------------+   +---------------+
   |  Movable    |   |  Adjustable   |
   +-------------+   +---------------+
   | +move(dx,dy)|   | +resize(f)    |
   +-------------+   +---------------+
### الفرق بين Overloading و Overriding

**Overloading (تعدد الأشكال):**
هو عندما نستخدم نفس اسم الدالة لكن بعدد أو نوع مختلف من المعاملات (parameters) في نفس الكلاس.

**مثال من الكود:**
```java
public double distance(SimpleLocation other)
public double distance(double lat, double lon)
