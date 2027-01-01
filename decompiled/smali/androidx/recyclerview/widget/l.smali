.class Landroidx/recyclerview/widget/l;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static a(Landroidx/recyclerview/widget/RecyclerView$a0;Landroidx/recyclerview/widget/j;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$o;Z)I
    .registers 7

    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$o;->J()I

    move-result v0

    if-eqz v0, :cond_37

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$a0;->b()I

    move-result p0

    if-eqz p0, :cond_37

    if-eqz p2, :cond_37

    if-nez p3, :cond_13

    goto/32 :goto_37

    :cond_13
    if-nez p5, :cond_25

    invoke-virtual {p4, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result p0

    invoke-virtual {p4, p3}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result p1

    sub-int/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->abs(I)I

    move-result p0

    add-int/lit8 p0, p0, 0x1

    return p0

    :cond_25
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/j;->d(Landroid/view/View;)I

    move-result p0

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/j;->g(Landroid/view/View;)I

    move-result p2

    sub-int/2addr p0, p2

    invoke-virtual {p1}, Landroidx/recyclerview/widget/j;->n()I

    move-result p1

    invoke-static {p1, p0}, Ljava/lang/Math;->min(II)I

    move-result p0

    return p0

    :cond_37
    :goto_37
    const/4 p0, 0x0

    return p0
.end method

.method static b(Landroidx/recyclerview/widget/RecyclerView$a0;Landroidx/recyclerview/widget/j;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$o;ZZ)I
    .registers 11

    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$o;->J()I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_74

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$a0;->b()I

    move-result v0

    if-eqz v0, :cond_74

    if-eqz p2, :cond_74

    if-nez p3, :cond_14

    goto/32 :goto_74

    :cond_14
    invoke-virtual {p4, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result v0

    invoke-virtual {p4, p3}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result v2

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {p4, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result v2

    invoke-virtual {p4, p3}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    if-eqz p6, :cond_3c

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$a0;->b()I

    move-result p0

    sub-int/2addr p0, v2

    add-int/lit8 p0, p0, -0x1

    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    move-result p0

    goto/32 :goto_40

    :cond_3c
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result p0

    :goto_40
    if-nez p5, :cond_43

    return p0

    :cond_43
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/j;->d(Landroid/view/View;)I

    move-result p5

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/j;->g(Landroid/view/View;)I

    move-result p6

    sub-int/2addr p5, p6

    invoke-static {p5}, Ljava/lang/Math;->abs(I)I

    move-result p5

    invoke-virtual {p4, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result p6

    invoke-virtual {p4, p3}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result p3

    sub-int/2addr p6, p3

    invoke-static {p6}, Ljava/lang/Math;->abs(I)I

    move-result p3

    add-int/lit8 p3, p3, 0x1

    int-to-float p4, p5

    int-to-float p3, p3

    div-float/2addr p4, p3

    int-to-float p0, p0

    mul-float/2addr p0, p4

    invoke-virtual {p1}, Landroidx/recyclerview/widget/j;->m()I

    move-result p3

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/j;->g(Landroid/view/View;)I

    move-result p1

    sub-int/2addr p3, p1

    int-to-float p1, p3

    add-float/2addr p0, p1

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0

    :cond_74
    :goto_74
    return v1
.end method

.method static c(Landroidx/recyclerview/widget/RecyclerView$a0;Landroidx/recyclerview/widget/j;Landroid/view/View;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$o;Z)I
    .registers 7

    invoke-virtual {p4}, Landroidx/recyclerview/widget/RecyclerView$o;->J()I

    move-result v0

    if-eqz v0, :cond_3d

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$a0;->b()I

    move-result v0

    if-eqz v0, :cond_3d

    if-eqz p2, :cond_3d

    if-nez p3, :cond_13

    goto/32 :goto_3d

    :cond_13
    if-nez p5, :cond_1a

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$a0;->b()I

    move-result p0

    return p0

    :cond_1a
    invoke-virtual {p1, p3}, Landroidx/recyclerview/widget/j;->d(Landroid/view/View;)I

    move-result p5

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/j;->g(Landroid/view/View;)I

    move-result p1

    sub-int/2addr p5, p1

    invoke-virtual {p4, p2}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result p1

    invoke-virtual {p4, p3}, Landroidx/recyclerview/widget/RecyclerView$o;->h0(Landroid/view/View;)I

    move-result p2

    sub-int/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    int-to-float p2, p5

    int-to-float p1, p1

    div-float/2addr p2, p1

    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$a0;->b()I

    move-result p0

    int-to-float p0, p0

    mul-float/2addr p2, p0

    float-to-int p0, p2

    return p0

    :cond_3d
    :goto_3d
    const/4 p0, 0x0

    return p0
.end method
