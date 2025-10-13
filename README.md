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
