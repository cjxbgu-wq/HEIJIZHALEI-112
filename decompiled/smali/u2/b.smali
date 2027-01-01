.class Lu2/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V
    .registers 3

    const-string/jumbo v0, "<this>"

    invoke-static {p0, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string/jumbo v0, "exception"

    invoke-static {p1, v0}, Le3/f;->e(Ljava/lang/Object;Ljava/lang/String;)V

    if-eq p0, p1, :cond_13

    sget-object v0, Lz2/b;->a:Lz2/a;

    invoke-virtual {v0, p0, p1}, Lz2/a;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_13
    return-void
.end method
