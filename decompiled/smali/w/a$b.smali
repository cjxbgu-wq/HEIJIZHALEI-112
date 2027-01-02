.class Lw/a$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# static fields
.field private static final f:[B


# instance fields
.field private final a:Ljava/lang/CharSequence;

.field private final b:Z

.field private final c:I

.field private d:I

.field private e:C


# direct methods
.method static constructor <clinit>()V
    .registers 4

    const/16 v0, 0x700

    new-array v1, v0, [B

    sput-object v1, Lw/a$b;->f:[B

    const/4 v1, 0x0

    :goto_7
    if-ge v1, v0, :cond_16

    sget-object v2, Lw/a$b;->f:[B

    invoke-static {v1}, Ljava/lang/Character;->getDirectionality(I)B

    move-result v3

    aput-byte v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_7

    :cond_16
    return-void
.end method

.method constructor <init>(Ljava/lang/CharSequence;Z)V
    .registers 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    iput-boolean p2, p0, Lw/a$b;->b:Z

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p1

    iput p1, p0, Lw/a$b;->c:I

    return-void
.end method

.method private static c(C)B
    .registers 2

    const/16 v0, 0x700

    if-ge p0, v0, :cond_b

    sget-object v0, Lw/a$b;->f:[B

    aget-byte p0, v0, p0

    goto/32 :goto_f

    :cond_b
    invoke-static {p0}, Ljava/lang/Character;->getDirectionality(C)B

    move-result p0

    :goto_f
    return p0
.end method

.method private f()B
    .registers 5

    iget v0, p0, Lw/a$b;->d:I

    :cond_2
    iget v1, p0, Lw/a$b;->d:I

    const/16 v2, 0x3b

    if-lez v1, :cond_1d

    iget-object v3, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lw/a$b;->d:I

    invoke-interface {v3, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    iput-char v1, p0, Lw/a$b;->e:C

    const/16 v3, 0x26

    if-ne v1, v3, :cond_1b

    const/16 v0, 0xc

    return v0

    :cond_1b
    if-ne v1, v2, :cond_2

    :cond_1d
    iput v0, p0, Lw/a$b;->d:I

    iput-char v2, p0, Lw/a$b;->e:C

    const/16 v0, 0xd

    return v0
.end method

.method private g()B
    .registers 4

    :goto_0
    iget v0, p0, Lw/a$b;->d:I

    iget v1, p0, Lw/a$b;->c:I

    if-ge v0, v1, :cond_19

    iget-object v1, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lw/a$b;->d:I

    invoke-interface {v1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    iput-char v0, p0, Lw/a$b;->e:C

    const/16 v1, 0x3b

    if-eq v0, v1, :cond_19

    goto/32 :goto_0

    :cond_19
    const/16 v0, 0xc

    return v0
.end method

.method private h()B
    .registers 5

    iget v0, p0, Lw/a$b;->d:I

    :cond_2
    iget v1, p0, Lw/a$b;->d:I

    const/16 v2, 0x3e

    if-lez v1, :cond_3d

    iget-object v3, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    add-int/lit8 v1, v1, -0x1

    iput v1, p0, Lw/a$b;->d:I

    invoke-interface {v3, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    iput-char v1, p0, Lw/a$b;->e:C

    const/16 v3, 0x3c

    if-ne v1, v3, :cond_1b

    const/16 v0, 0xc

    return v0

    :cond_1b
    if-ne v1, v2, :cond_20

    goto/32 :goto_3d

    :cond_20
    const/16 v2, 0x22

    if-eq v1, v2, :cond_28

    const/16 v2, 0x27

    if-ne v1, v2, :cond_2

    :cond_28
    :goto_28
    iget v2, p0, Lw/a$b;->d:I

    if-lez v2, :cond_2

    iget-object v3, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    add-int/lit8 v2, v2, -0x1

    iput v2, p0, Lw/a$b;->d:I

    invoke-interface {v3, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    iput-char v2, p0, Lw/a$b;->e:C

    if-eq v2, v1, :cond_2

    goto/32 :goto_28

    :cond_3d
    :goto_3d
    iput v0, p0, Lw/a$b;->d:I

    iput-char v2, p0, Lw/a$b;->e:C

    const/16 v0, 0xd

    return v0
.end method

.method private i()B
    .registers 6

    iget v0, p0, Lw/a$b;->d:I

    :cond_2
    iget v1, p0, Lw/a$b;->d:I

    iget v2, p0, Lw/a$b;->c:I

    if-ge v1, v2, :cond_3a

    iget-object v2, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    add-int/lit8 v3, v1, 0x1

    iput v3, p0, Lw/a$b;->d:I

    invoke-interface {v2, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    iput-char v1, p0, Lw/a$b;->e:C

    const/16 v2, 0x3e

    if-ne v1, v2, :cond_1b

    const/16 v0, 0xc

    return v0

    :cond_1b
    const/16 v2, 0x22

    if-eq v1, v2, :cond_23

    const/16 v2, 0x27

    if-ne v1, v2, :cond_2

    :cond_23
    :goto_23
    iget v2, p0, Lw/a$b;->d:I

    iget v3, p0, Lw/a$b;->c:I

    if-ge v2, v3, :cond_2

    iget-object v3, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    add-int/lit8 v4, v2, 0x1

    iput v4, p0, Lw/a$b;->d:I

    invoke-interface {v3, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    iput-char v2, p0, Lw/a$b;->e:C

    if-eq v2, v1, :cond_2

    goto/32 :goto_23

    :cond_3a
    iput v0, p0, Lw/a$b;->d:I

    const/16 v0, 0x3c

    iput-char v0, p0, Lw/a$b;->e:C

    const/16 v0, 0xd

    return v0
.end method


# virtual methods
.method a()B
    .registers 4

    iget-object v0, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    iget v1, p0, Lw/a$b;->d:I

    add-int/lit8 v1, v1, -0x1

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    iput-char v0, p0, Lw/a$b;->e:C

    invoke-static {v0}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result v0

    if-eqz v0, :cond_28

    iget-object v0, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    iget v1, p0, Lw/a$b;->d:I

    invoke-static {v0, v1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v0

    iget v1, p0, Lw/a$b;->d:I

    invoke-static {v0}, Ljava/lang/Character;->charCount(I)I

    move-result v2

    sub-int/2addr v1, v2

    iput v1, p0, Lw/a$b;->d:I

    invoke-static {v0}, Ljava/lang/Character;->getDirectionality(I)B

    move-result v0

    return v0

    :cond_28
    iget v0, p0, Lw/a$b;->d:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lw/a$b;->d:I

    iget-char v0, p0, Lw/a$b;->e:C

    invoke-static {v0}, Lw/a$b;->c(C)B

    move-result v0

    iget-boolean v1, p0, Lw/a$b;->b:Z

    if-eqz v1, :cond_4d

    iget-char v1, p0, Lw/a$b;->e:C

    const/16 v2, 0x3e

    if-ne v1, v2, :cond_45

    invoke-direct {p0}, Lw/a$b;->h()B

    move-result v0

    goto/32 :goto_4d

    :cond_45
    const/16 v2, 0x3b

    if-ne v1, v2, :cond_4d

    invoke-direct {p0}, Lw/a$b;->f()B

    move-result v0

    :cond_4d
    :goto_4d
    return v0
.end method

.method b()B
    .registers 4

    iget-object v0, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    iget v1, p0, Lw/a$b;->d:I

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    iput-char v0, p0, Lw/a$b;->e:C

    invoke-static {v0}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result v0

    if-eqz v0, :cond_26

    iget-object v0, p0, Lw/a$b;->a:Ljava/lang/CharSequence;

    iget v1, p0, Lw/a$b;->d:I

    invoke-static {v0, v1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v0

    iget v1, p0, Lw/a$b;->d:I

    invoke-static {v0}, Ljava/lang/Character;->charCount(I)I

    move-result v2

    add-int/2addr v1, v2

    iput v1, p0, Lw/a$b;->d:I

    invoke-static {v0}, Ljava/lang/Character;->getDirectionality(I)B

    move-result v0

    return v0

    :cond_26
    iget v0, p0, Lw/a$b;->d:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lw/a$b;->d:I

    iget-char v0, p0, Lw/a$b;->e:C

    invoke-static {v0}, Lw/a$b;->c(C)B

    move-result v0

    iget-boolean v1, p0, Lw/a$b;->b:Z

    if-eqz v1, :cond_4b

    iget-char v1, p0, Lw/a$b;->e:C

    const/16 v2, 0x3c

    if-ne v1, v2, :cond_43

    invoke-direct {p0}, Lw/a$b;->i()B

    move-result v0

    goto/32 :goto_4b

    :cond_43
    const/16 v2, 0x26

    if-ne v1, v2, :cond_4b

    invoke-direct {p0}, Lw/a$b;->g()B

    move-result v0

    :cond_4b
    :goto_4b
    return v0
.end method

.method d()I
    .registers 9

    const/4 v0, 0x0

    iput v0, p0, Lw/a$b;->d:I

    const/4 v1, -0x1

    const/4 v2, 0x1

    move v3, v0

    move v4, v3

    move v5, v4

    :cond_8
    :goto_8
    iget v6, p0, Lw/a$b;->d:I

    iget v7, p0, Lw/a$b;->c:I

    if-ge v6, v7, :cond_41

    if-nez v3, :cond_41

    invoke-virtual {p0}, Lw/a$b;->b()B

    move-result v6

    if-eqz v6, :cond_3a

    if-eq v6, v2, :cond_37

    const/4 v7, 0x2

    if-eq v6, v7, :cond_37

    const/16 v7, 0x9

    if-eq v6, v7, :cond_8

    packed-switch v6, :pswitch_data_66

    goto/32 :goto_3d

    :pswitch_25
    add-int/lit8 v5, v5, -0x1

    move v4, v0

    goto/32 :goto_8

    :pswitch_2b
    add-int/lit8 v5, v5, 0x1

    move v4, v2

    goto/32 :goto_8

    :pswitch_31
    add-int/lit8 v5, v5, 0x1

    move v4, v1

    goto/32 :goto_8

    :cond_37
    if-nez v5, :cond_3d

    return v2

    :cond_3a
    if-nez v5, :cond_3d

    return v1

    :cond_3d
    :goto_3d
    move v3, v5

    goto/32 :goto_8

    :cond_41
    if-nez v3, :cond_44

    return v0

    :cond_44
    if-eqz v4, :cond_47

    return v4

    :cond_47
    :goto_47
    iget v4, p0, Lw/a$b;->d:I

    if-lez v4, :cond_65

    invoke-virtual {p0}, Lw/a$b;->a()B

    move-result v4

    packed-switch v4, :pswitch_data_74

    goto/32 :goto_47

    :pswitch_55
    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_47

    :pswitch_5a
    if-ne v3, v5, :cond_60

    return v2

    :pswitch_5d
    if-ne v3, v5, :cond_60

    return v1

    :cond_60
    add-int/lit8 v5, v5, -0x1

    goto/32 :goto_47

    :cond_65
    return v0

    :pswitch_data_66
    .packed-switch 0xe
        :pswitch_31
        :pswitch_31
        :pswitch_2b
        :pswitch_2b
        :pswitch_25
    .end packed-switch

    :pswitch_data_74
    .packed-switch 0xe
        :pswitch_5d
        :pswitch_5d
        :pswitch_5a
        :pswitch_5a
        :pswitch_55
    .end packed-switch
.end method

.method e()I
    .registers 8

    iget v0, p0, Lw/a$b;->c:I

    iput v0, p0, Lw/a$b;->d:I

    const/4 v0, 0x0

    move v1, v0

    :goto_6
    move v2, v1

    :cond_7
    :goto_7
    iget v3, p0, Lw/a$b;->d:I

    if-lez v3, :cond_44

    invoke-virtual {p0}, Lw/a$b;->a()B

    move-result v3

    const/4 v4, -0x1

    if-eqz v3, :cond_3c

    const/4 v5, 0x1

    if-eq v3, v5, :cond_34

    const/4 v6, 0x2

    if-eq v3, v6, :cond_34

    const/16 v6, 0x9

    if-eq v3, v6, :cond_7

    packed-switch v3, :pswitch_data_46

    if-nez v2, :cond_7

    goto/32 :goto_41

    :pswitch_24
    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_7

    :pswitch_29
    if-ne v2, v1, :cond_2f

    return v5

    :pswitch_2c
    if-ne v2, v1, :cond_2f

    return v4

    :cond_2f
    add-int/lit8 v1, v1, -0x1

    goto/32 :goto_7

    :cond_34
    if-nez v1, :cond_37

    return v5

    :cond_37
    if-nez v2, :cond_7

    goto/32 :goto_41

    :cond_3c
    if-nez v1, :cond_3f

    return v4

    :cond_3f
    if-nez v2, :cond_7

    :goto_41
    goto/32 :goto_6

    :cond_44
    return v0

    nop

    :pswitch_data_46
    .packed-switch 0xe
        :pswitch_2c
        :pswitch_2c
        :pswitch_29
        :pswitch_29
        :pswitch_24
    .end packed-switch
.end method
