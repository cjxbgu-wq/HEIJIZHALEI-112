.class Lj3/m;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/Appendable;Ljava/lang/Object;Ld3/b;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Appendable;",
            "TT;",
            "Ld3/b<",
            "-TT;+",
            "Ljava/lang/CharSequence;",
            ">;)V"
        }
    .end annotation

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_14

    invoke-interface {p2, p1}, Ld3/b;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    :goto_c
    check-cast p1, Ljava/lang/CharSequence;

    :goto_e
    invoke-interface {p0, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    goto/32 :goto_38

    :cond_14
    if-nez p1, :cond_1a

    const/4 p2, 0x1

    goto/32 :goto_1c

    :cond_1a
    instance-of p2, p1, Ljava/lang/CharSequence;

    :goto_1c
    if-eqz p2, :cond_21

    goto/32 :goto_c

    :cond_21
    instance-of p2, p1, Ljava/lang/Character;

    if-eqz p2, :cond_31

    check-cast p1, Ljava/lang/Character;

    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    move-result p1

    invoke-interface {p0, p1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    goto/32 :goto_38

    :cond_31
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    goto/32 :goto_e

    :goto_38
    return-void
.end method
