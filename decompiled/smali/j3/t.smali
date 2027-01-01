.class Lj3/t;
.super Lj3/s;
.source "SourceFile"


# direct methods
.method public static f(Ljava/lang/String;)Ljava/lang/Integer;
    .registers 2

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lj3/t;->g(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method public static final g(Ljava/lang/String;I)Ljava/lang/Integer;
    .registers 12

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lj3/a;->a(I)I

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_11

    return-object v1

    :cond_11
    const/4 v2, 0x0

    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x30

    invoke-static {v3, v4}, Le3/f;->f(II)I

    move-result v4

    const v5, -0x7fffffff

    const/4 v6, 0x1

    if-gez v4, :cond_38

    if-ne v0, v6, :cond_25

    return-object v1

    :cond_25
    const/16 v4, 0x2d

    if-ne v3, v4, :cond_2f

    const/high16 v5, -0x80000000

    move v3, v6

    goto/32 :goto_3a

    :cond_2f
    const/16 v4, 0x2b

    if-ne v3, v4, :cond_37

    move v3, v2

    goto/32 :goto_3a

    :cond_37
    return-object v1

    :cond_38
    move v3, v2

    move v6, v3

    :goto_3a
    const v4, -0x38e38e3

    move v7, v4

    :goto_3e
    if-ge v6, v0, :cond_60

    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v8

    invoke-static {v8, p1}, Lj3/b;->b(CI)I

    move-result v8

    if-gez v8, :cond_4b

    return-object v1

    :cond_4b
    if-ge v2, v7, :cond_54

    if-ne v7, v4, :cond_53

    div-int v7, v5, p1

    if-ge v2, v7, :cond_54

    :cond_53
    return-object v1

    :cond_54
    mul-int/2addr v2, p1

    add-int v9, v5, v8

    if-ge v2, v9, :cond_5a

    return-object v1

    :cond_5a
    sub-int/2addr v2, v8

    add-int/lit8 v6, v6, 0x1

    goto/32 :goto_3e

    :cond_60
    if-eqz v3, :cond_69

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    goto/32 :goto_6e

    :cond_69
    neg-int p0, v2

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    :goto_6e
    return-object p0
.end method
