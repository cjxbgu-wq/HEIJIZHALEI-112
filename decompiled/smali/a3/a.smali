.class public La3/a;
.super Lz2/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La3/a$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Lz2/a;-><init>()V

    return-void
.end method

.method private final b(I)Z
    .registers 3

    sget-object v0, La3/a$a;->b:Ljava/lang/Integer;

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-lt v0, p1, :cond_d

    goto/32 :goto_11

    :cond_d
    const/4 p1, 0x0

    goto/32 :goto_12

    :cond_11
    :goto_11
    const/4 p1, 0x1

    :goto_12
    return p1
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    .registers 4

    const-string/jumbo v0, "cause"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "exception"

    invoke-static {p2, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x13

    invoke-direct {p0, v0}, La3/a;->b(I)Z

    move-result v0

    if-eqz v0, :cond_1a

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    goto/32 :goto_1d

    :cond_1a
    invoke-super {p0, p1, p2}, Lz2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_1d
    return-void
.end method
