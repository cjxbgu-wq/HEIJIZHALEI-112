.class public final Lo3/a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .registers 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Le3/d;)V
    .registers 2

    invoke-direct {p0}, Lo3/a$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Lo3/a$a;Ll3/u;Ll3/u;)Ll3/u;
    .registers 3

    invoke-direct {p0, p1, p2}, Lo3/a$a;->b(Ll3/u;Ll3/u;)Ll3/u;

    move-result-object p0

    return-object p0
.end method

.method private final b(Ll3/u;Ll3/u;)Ll3/u;
    .registers 12

    new-instance v0, Ll3/u$a;

    invoke-direct {v0}, Ll3/u$a;-><init>()V

    invoke-virtual {p1}, Ll3/u;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_b
    if-ge v3, v1, :cond_47

    invoke-virtual {p1, v3}, Ll3/u;->c(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v3}, Ll3/u;->e(I)Ljava/lang/String;

    move-result-object v5

    const-string/jumbo v6, "Warning"

    const/4 v7, 0x1

    invoke-static {v6, v4, v7}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_2d

    const/4 v6, 0x2

    const/4 v7, 0x0

    const-string/jumbo v8, "1"

    invoke-static {v5, v8, v2, v6, v7}, Lj3/l;->x(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2d

    goto/32 :goto_42

    :cond_2d
    invoke-direct {p0, v4}, Lo3/a$a;->c(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_3f

    invoke-direct {p0, v4}, Lo3/a$a;->d(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_3f

    invoke-virtual {p2, v4}, Ll3/u;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_42

    :cond_3f
    invoke-virtual {v0, v4, v5}, Ll3/u$a;->c(Ljava/lang/String;Ljava/lang/String;)Ll3/u$a;

    :cond_42
    :goto_42
    add-int/lit8 v3, v3, 0x1

    goto/32 :goto_b

    :cond_47
    invoke-virtual {p2}, Ll3/u;->size()I

    move-result p1

    :goto_4b
    if-ge v2, p1, :cond_69

    invoke-virtual {p2, v2}, Ll3/u;->c(I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lo3/a$a;->c(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_64

    invoke-direct {p0, v1}, Lo3/a$a;->d(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_64

    invoke-virtual {p2, v2}, Ll3/u;->e(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Ll3/u$a;->c(Ljava/lang/String;Ljava/lang/String;)Ll3/u$a;

    :cond_64
    add-int/lit8 v2, v2, 0x1

    goto/32 :goto_4b

    :cond_69
    invoke-virtual {v0}, Ll3/u$a;->d()Ll3/u;

    move-result-object p1

    return-object p1
.end method

.method private final c(Ljava/lang/String;)Z
    .registers 4

    const-string/jumbo v0, "Content-Length"

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_20

    const-string/jumbo v0, "Content-Encoding"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_20

    const-string/jumbo v0, "Content-Type"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_1f

    goto/32 :goto_20

    :cond_1f
    const/4 v1, 0x0

    :cond_20
    :goto_20
    return v1
.end method

.method private final d(Ljava/lang/String;)Z
    .registers 4

    const-string/jumbo v0, "Connection"

    const/4 v1, 0x1

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "Keep-Alive"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "Proxy-Authenticate"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "Proxy-Authorization"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "TE"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "Trailers"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "Transfer-Encoding"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_4c

    const-string/jumbo v0, "Upgrade"

    invoke-static {v0, p1, v1}, Lj3/l;->l(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result p1

    if-nez p1, :cond_4c

    goto/32 :goto_4d

    :cond_4c
    const/4 v1, 0x0

    :goto_4d
    return v1
.end method
