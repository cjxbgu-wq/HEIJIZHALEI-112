.class Lw/d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw/d$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field static final b:Lw/d$a;


# instance fields
.field private final a:Z


# direct methods
.method static constructor <clinit>()V
    .registers 2

    new-instance v0, Lw/d$a;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lw/d$a;-><init>(Z)V

    sput-object v0, Lw/d$a;->b:Lw/d$a;

    return-void
.end method

.method private constructor <init>(Z)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lw/d$a;->a:Z

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/CharSequence;II)I
    .registers 8

    add-int/2addr p3, p2

    const/4 v0, 0x0

    move v1, v0

    :goto_3
    if-ge p2, p3, :cond_29

    invoke-interface {p1, p2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    invoke-static {v2}, Ljava/lang/Character;->getDirectionality(C)B

    move-result v2

    invoke-static {v2}, Lw/d;->a(I)I

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1e

    if-eq v2, v3, :cond_19

    goto/32 :goto_24

    :cond_19
    iget-boolean v1, p0, Lw/d$a;->a:Z

    if-nez v1, :cond_23

    return v3

    :cond_1e
    iget-boolean v1, p0, Lw/d$a;->a:Z

    if-eqz v1, :cond_23

    return v0

    :cond_23
    move v1, v3

    :goto_24
    add-int/lit8 p2, p2, 0x1

    goto/32 :goto_3

    :cond_29
    if-eqz v1, :cond_2e

    iget-boolean p1, p0, Lw/d$a;->a:Z

    return p1

    :cond_2e
    const/4 p1, 0x2

    return p1
.end method
