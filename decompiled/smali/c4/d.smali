.class public final Lc4/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a([IIII)I
    .registers 6

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    add-int/lit8 p3, p3, -0x1

    :goto_8
    if-gt p2, p3, :cond_1f

    add-int v0, p2, p3

    ushr-int/lit8 v0, v0, 0x1

    aget v1, p0, v0

    if-ge v1, p1, :cond_17

    add-int/lit8 p2, v0, 0x1

    goto/32 :goto_8

    :cond_17
    if-le v1, p1, :cond_1e

    add-int/lit8 p3, v0, -0x1

    goto/32 :goto_8

    :cond_1e
    return v0

    :cond_1f
    neg-int p0, p2

    add-int/lit8 p0, p0, -0x1

    return p0
.end method

.method public static final b(Lb4/d0;I)I
    .registers 4

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lb4/d0;->F()[I

    move-result-object v0

    add-int/lit8 p1, p1, 0x1

    invoke-virtual {p0}, Lb4/d0;->G()[[B

    move-result-object p0

    array-length p0, p0

    const/4 v1, 0x0

    invoke-static {v0, p1, v1, p0}, Lc4/d;->a([IIII)I

    move-result p0

    if-ltz p0, :cond_1b

    goto/32 :goto_1c

    :cond_1b
    not-int p0, p0

    :goto_1c
    return p0
.end method
