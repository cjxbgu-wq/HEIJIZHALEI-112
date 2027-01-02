.class public Lcom/nvshen/chmp4/MainActivity;
.super Landroidx/appcompat/app/c;


# instance fields
.field private u:Ljava/lang/String;

.field private v:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x34

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .registers 2

    invoke-direct {p0}, Landroidx/appcompat/app/c;-><init>()V

    const-string/jumbo v0, ""

    iput-object v0, p0, Lcom/nvshen/chmp4/MainActivity;->u:Ljava/lang/String;

    const/16 v0, 0xb

    iput v0, p0, Lcom/nvshen/chmp4/MainActivity;->v:I

    return-void
.end method

.method public static synthetic H(Lcom/nvshen/chmp4/MainActivity;Landroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;IILjava/lang/String;)V
    .registers 6

    invoke-direct/range {p0 .. p5}, Lcom/nvshen/chmp4/MainActivity;->W(Landroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;IILjava/lang/String;)V

    return-void
.end method

.method public static synthetic I(Lcom/nvshen/chmp4/MainActivity;Ljava/lang/String;ILjava/lang/String;)V
    .registers 4

    invoke-direct {p0, p1, p2, p3}, Lcom/nvshen/chmp4/MainActivity;->U(Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method public static synthetic J(Lcom/nvshen/chmp4/MainActivity;Lcom/nvshen/chmp4/d;IILjava/lang/String;)V
    .registers 5

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/nvshen/chmp4/MainActivity;->V(Lcom/nvshen/chmp4/d;IILjava/lang/String;)V

    return-void
.end method

.method static synthetic K(Lcom/nvshen/chmp4/MainActivity;I)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/nvshen/chmp4/MainActivity;->O(I)V

    return-void
.end method

.method static synthetic L(Lcom/nvshen/chmp4/MainActivity;Ljava/lang/String;I)V
    .registers 3

    invoke-direct {p0, p1, p2}, Lcom/nvshen/chmp4/MainActivity;->X(Ljava/lang/String;I)V

    return-void
.end method

.method private N()Z
    .registers 3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const-string/jumbo v1, "file /system/bin/cameraserver"

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v1

    invoke-virtual {v1, v0}, Ls2/b$d;->K(Ljava/util/List;)Ls2/b$d;

    move-result-object v1

    invoke-virtual {v1}, Ls2/b$d;->i()Ls2/b$e;

    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string/jumbo v1, "64-bit"

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_35

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    const/16 v1, 0x40

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->R(I)V

    :cond_35
    const/4 v0, 0x1

    return v0
.end method

.method private O(I)V
    .registers 4

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    const v1, 0x7f10007d

    invoke-virtual {p0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->i(Ljava/lang/String;)Landroid/app/ProgressDialog;

    new-instance v1, Lcom/nvshen/chmp4/e;

    invoke-direct {v1, p0, v0, p1}, Lcom/nvshen/chmp4/e;-><init>(Lcom/nvshen/chmp4/MainActivity;Lcom/nvshen/chmp4/d;I)V

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->b0(Lcom/nvshen/chmp4/d$e;)V

    return-void
.end method

.method private Q(Ljava/lang/String;II)V
    .registers 14

    const/16 v0, 0xa

    if-ge p2, v0, :cond_5

    return-void

    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "\\."

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-ne v2, v4, :cond_33

    aget-object v2, v1, v3

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v7, "."

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v1, v1, v5

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto/32 :goto_37

    :cond_33
    const-string/jumbo v1, ""

    move-object v2, p1

    :goto_37
    const/16 v6, 0x20

    if-ne p3, v6, :cond_41

    const-string/jumbo v6, "bin"

    goto/32 :goto_44

    :cond_41
    const-string/jumbo v6, "bin64"

    :goto_44
    :try_start_44
    sget-object v7, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string/jumbo v8, "%s/%s-%d%d%s"

    const/4 v9, 0x5

    new-array v9, v9, [Ljava/lang/Object;

    aput-object v6, v9, v3

    aput-object v2, v9, v5

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    aput-object v2, v9, v4

    const/4 v2, 0x3

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v9, v2

    const/4 v2, 0x4

    aput-object v1, v9, v2

    invoke-static {v7, v8, v9}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v2, "%s/%s"

    new-array v4, v4, [Ljava/lang/Object;

    aput-object v0, v4, v3

    aput-object p1, v4, v5

    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Lcom/nvshen/chmp4/MainActivity;->P(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_74
    .catch Ljava/io/IOException; {:try_start_44 .. :try_end_74} :catch_77

    goto/32 :goto_98

    :catch_77
    move-exception v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "copyDown err "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "mp4Camera"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    sub-int/2addr p2, v5

    invoke-direct {p0, p1, p2, p3}, Lcom/nvshen/chmp4/MainActivity;->Q(Ljava/lang/String;II)V

    :goto_98
    return-void
.end method

.method private R()V
    .registers 10

    invoke-virtual {p0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    :try_start_8
    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v2

    invoke-virtual {v2}, Lcom/nvshen/chmp4/d;->q()I

    move-result v2

    const/16 v3, 0x40

    const/4 v2, 0x2

    const-string/jumbo v3, "sh"

    const-string/jumbo v4, "chmp4.sh"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    move v5, v4

    :goto_25
    if-ge v5, v2, :cond_46

    aget-object v6, v3, v5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v8, "/"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p0, v6, v7}, Lcom/nvshen/chmp4/MainActivity;->P(Ljava/lang/String;Ljava/lang/String;)V

    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_25

    :cond_46
    const/4 v2, 0x4

    const-string/jumbo v3, "CHMP4"

    const-string/jumbo v5, "libCHMP4.so"

    const-string/jumbo v6, "libshadowhook.so"

    const-string/jumbo v7, "libhookProxy.so"

    filled-new-array {v3, v5, v6, v7}, [Ljava/lang/String;

    move-result-object v3

    move v5, v4

    :goto_58
    if-ge v5, v2, :cond_6c

    aget-object v6, v3, v5

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v7

    invoke-virtual {v7}, Lcom/nvshen/chmp4/d;->q()I

    move-result v7

    invoke-direct {p0, v6, v1, v7}, Lcom/nvshen/chmp4/MainActivity;->Q(Ljava/lang/String;II)V

    add-int/lit8 v5, v5, 0x1

    goto/32 :goto_58

    :cond_6c
    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const-string/jumbo v3, "chmod +x %s/sh"

    new-array v1, v1, [Ljava/lang/Object;

    aput-object v0, v1, v4

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v2, v4

    invoke-static {v2}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object v0

    const-string/jumbo v1, ""

    invoke-virtual {v0}, Ls2/b$e;->b()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, ","

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto/32 :goto_8f

    :cond_b3
    const-string/jumbo v0, "whoami"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ls2/b;->I([Ljava/lang/String;)Ls2/b$d;

    move-result-object v0

    invoke-virtual {v0}, Ls2/b$d;->i()Ls2/b$e;

    move-result-object v0

    const-string/jumbo v2, "HOOK"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v5, "result :"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v1, ",whomai:"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ls2/b$e;->c()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_ed
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_ed} :catch_f0

    goto/32 :goto_f4

    :catch_f0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_f4
    return-void
.end method

.method private synthetic U(Ljava/lang/String;ILjava/lang/String;)V
    .registers 6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "checkAndUpdateAPK body:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "mp4Camera"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const/16 v0, 0xc8

    if-eq p2, v0, :cond_31

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "checkAndUpdateAPK fail :"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_31
    const-string p2, "\n"

    invoke-virtual {p3, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p2

    array-length p3, p2

    const/4 v0, 0x2

    if-eq p3, v0, :cond_41

    const-string p1, "ignore update"

    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_41
    const/4 p3, 0x0

    aget-object p3, p2, p3

    invoke-virtual {p1, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_5f

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " is latest version"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_5f
    const/4 p1, 0x1

    aget-object p1, p2, p1

    const-string p3, "http"

    invoke-virtual {p1, p3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_70

    const-string p1, "invalid update url"

    invoke-static {v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_70
    new-instance p1, Lcom/nvshen/chmp4/MainActivity$d;

    invoke-direct {p1, p0, p2}, Lcom/nvshen/chmp4/MainActivity$d;-><init>(Lcom/nvshen/chmp4/MainActivity;[Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private synthetic V(Lcom/nvshen/chmp4/d;IILjava/lang/String;)V
    .registers 12

    new-instance v6, Lcom/nvshen/chmp4/MainActivity$b;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move v3, p3

    move-object v4, p4

    move v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/nvshen/chmp4/MainActivity$b;-><init>(Lcom/nvshen/chmp4/MainActivity;Lcom/nvshen/chmp4/d;ILjava/lang/String;I)V

    invoke-virtual {p0, v6}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private synthetic W(Landroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;IILjava/lang/String;)V
    .registers 15

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "downloadAPK "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v1, ", progress:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "mp4Camera"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lcom/nvshen/chmp4/MainActivity$e;

    move-object v2, v0

    move-object v3, p0

    move v4, p3

    move-object v5, p1

    move-object v6, p2

    move v7, p4

    move-object v8, p5

    invoke-direct/range {v2 .. v8}, Lcom/nvshen/chmp4/MainActivity$e;-><init>(Lcom/nvshen/chmp4/MainActivity;ILandroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;ILjava/lang/String;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method private X(Ljava/lang/String;I)V
    .registers 6

    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const v2, 0x7f10007c

    invoke-virtual {p0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v2, ":"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    const p1, 0x7f10007b

    invoke-virtual {p0, p1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lcom/nvshen/chmp4/MainActivity$a;

    invoke-direct {v1, p0, p2}, Lcom/nvshen/chmp4/MainActivity$a;-><init>(Lcom/nvshen/chmp4/MainActivity;I)V

    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog;->show()V

    const/4 p2, -0x2

    invoke-virtual {p1, p2}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object p1

    if-eqz p1, :cond_4d

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/widget/Button;->setVisibility(I)V

    :cond_4d
    return-void
.end method


# virtual methods
.method public M()V
    .registers 6

    invoke-virtual {p0}, Lcom/nvshen/chmp4/MainActivity;->T()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "checkAndUpdateAPK "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string/jumbo v3, "mp4Camera"

    invoke-static {v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v3, "/camera/"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v3

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v3, ".txt"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v0, v3, v4

    const-string/jumbo v4, "cur=%s"

    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/nvshen/chmp4/f;

    invoke-direct {v4, p0, v0}, Lcom/nvshen/chmp4/f;-><init>(Lcom/nvshen/chmp4/MainActivity;Ljava/lang/String;)V

    invoke-virtual {v1, v2, v3, v4}, Lcom/nvshen/chmp4/d;->n(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$e;)V

    return-void
.end method

.method protected P(Ljava/lang/String;Ljava/lang/String;)V
    .registers 6

    invoke-virtual {p0}, Landroidx/appcompat/app/c;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object p1

    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p2

    if-eqz p2, :cond_23

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    :cond_23
    new-instance p2, Ljava/io/FileOutputStream;

    invoke-direct {p2, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    const/16 v0, 0x400

    new-array v0, v0, [B

    :goto_2c
    invoke-virtual {p1, v0}, Ljava/io/InputStream;->read([B)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_4b

    if-nez v1, :cond_44

    invoke-virtual {p1}, Ljava/io/InputStream;->read()I

    move-result v1

    if-gez v1, :cond_3e

    goto/32 :goto_4b

    :cond_3e
    invoke-virtual {p2, v1}, Ljava/io/OutputStream;->write(I)V

    goto/32 :goto_2c

    :cond_44
    const/4 v2, 0x0

    invoke-virtual {p2, v0, v2, v1}, Ljava/io/OutputStream;->write([BII)V

    goto/32 :goto_2c

    :cond_4b
    :goto_4b
    invoke-virtual {p2}, Ljava/io/OutputStream;->close()V

    return-void
.end method

.method public S(Ljava/lang/String;Ljava/lang/String;)V
    .registers 8

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v1, "begin downloadAPK "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string/jumbo v1, "mp4Camera"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v1

    new-instance v2, Landroid/app/ProgressDialog;

    invoke-direct {v2, p0}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    const/16 v3, 0x64

    invoke-virtual {v2, v3}, Landroid/app/ProgressDialog;->setMax(I)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const v4, 0x7f10001e

    invoke-virtual {p0, v4}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/app/ProgressDialog;->setTitle(Ljava/lang/CharSequence;)V

    const v3, 0x7f10001b

    invoke-virtual {p0, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, Landroid/app/ProgressDialog;->setCancelable(Z)V

    const/4 v4, 0x1

    invoke-virtual {v2, v4}, Landroid/app/ProgressDialog;->setProgressStyle(I)V

    invoke-virtual {v2, v3}, Landroid/app/ProgressDialog;->setCanceledOnTouchOutside(Z)V

    invoke-virtual {v2, v3}, Landroid/app/ProgressDialog;->setIndeterminate(Z)V

    invoke-virtual {v2}, Landroid/app/ProgressDialog;->show()V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo v0, "/"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string/jumbo p1, ".apk"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lcom/nvshen/chmp4/g;

    invoke-direct {v0, p0, v2, v1}, Lcom/nvshen/chmp4/g;-><init>(Lcom/nvshen/chmp4/MainActivity;Landroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;)V

    invoke-virtual {v1, p2, p1, v0}, Lcom/nvshen/chmp4/d;->k(Ljava/lang/String;Ljava/lang/String;Lcom/nvshen/chmp4/d$h;)V

    return-void
.end method

.method public T()Ljava/lang/String;
    .registers 4

    invoke-virtual {p0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    :try_start_4
    invoke-virtual {p0}, Landroid/app/Activity;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;
    :try_end_f
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_4 .. :try_end_f} :catch_10

    return-object v0

    :catch_10
    move-exception v0

    invoke-virtual {v0}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    const-string/jumbo v0, ""

    return-object v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 8

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->r()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    const/4 v0, 0x1

    goto/32 :goto_10

    :cond_f
    move v0, v1

    :goto_10
    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v2

    invoke-virtual {v2, p0}, Lcom/nvshen/chmp4/d;->S(Landroid/content/Context;)V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v2

    invoke-virtual {v2}, Lcom/nvshen/chmp4/d;->p()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v4, "service "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string/jumbo v3, "mp4Camera"

    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    const v2, 0x7f110008

    invoke-virtual {p0, v2}, Landroidx/appcompat/app/c;->setTheme(I)V

    invoke-super {p0, p1}, Landroidx/appcompat/app/c;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, Lcom/nvshen/chmp4/MainActivity;->N()Z

    move-result p1

    if-nez p1, :cond_47

    return-void

    :cond_47
    const p1, 0x7f0c001c

    invoke-virtual {p0, p1}, Landroidx/appcompat/app/c;->setContentView(I)V

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object p1

    invoke-virtual {p1}, Lcom/nvshen/chmp4/k;->b()Landroid/os/IBinder;

    if-nez v0, :cond_5c

    invoke-direct {p0}, Lcom/nvshen/chmp4/MainActivity;->R()V

    invoke-direct {p0, v1}, Lcom/nvshen/chmp4/MainActivity;->O(I)V

    :cond_5c
    const p1, 0x7f09004b

    invoke-virtual {p0, p1}, Landroidx/appcompat/app/c;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;

    invoke-virtual {p0}, Landroidx/fragment/app/d;->p()Landroidx/fragment/app/i;

    move-result-object v2

    new-instance v3, Lcom/nvshen/chmp4/MainActivity$c;

    invoke-direct {v3, p0, v2}, Lcom/nvshen/chmp4/MainActivity$c;-><init>(Lcom/nvshen/chmp4/MainActivity;Landroidx/fragment/app/i;)V

    invoke-virtual {p1, v3}, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;->s(Lcom/ashokvarma/bottomnavigation/BottomNavigationBar$c;)Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;

    new-instance v2, Lcom/ashokvarma/bottomnavigation/c;

    const v3, 0x7f1000b1

    invoke-virtual {p0, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v3

    const v4, 0x7f0d0002

    invoke-direct {v2, v4, v3}, Lcom/ashokvarma/bottomnavigation/c;-><init>(ILjava/lang/String;)V

    invoke-virtual {p1, v2}, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;->e(Lcom/ashokvarma/bottomnavigation/c;)Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;

    move-result-object v2

    new-instance v3, Lcom/ashokvarma/bottomnavigation/c;

    const v5, 0x7f1000af

    invoke-virtual {p0, v5}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lcom/ashokvarma/bottomnavigation/c;-><init>(ILjava/lang/String;)V

    invoke-virtual {v2, v3}, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;->e(Lcom/ashokvarma/bottomnavigation/c;)Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;

    move-result-object v2

    new-instance v3, Lcom/ashokvarma/bottomnavigation/c;

    const v5, 0x7f1000b2

    invoke-virtual {p0, v5}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lcom/ashokvarma/bottomnavigation/c;-><init>(ILjava/lang/String;)V

    invoke-virtual {v2, v3}, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;->e(Lcom/ashokvarma/bottomnavigation/c;)Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;->j()V

    invoke-virtual {p1, v1}, Lcom/ashokvarma/bottomnavigation/BottomNavigationBar;->n(I)V

    invoke-virtual {p0}, Landroidx/appcompat/app/c;->y()Landroidx/appcompat/app/a;

    move-result-object p1

    if-eqz p1, :cond_b7

    invoke-virtual {p0}, Landroidx/appcompat/app/c;->y()Landroidx/appcompat/app/a;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/appcompat/app/a;->l()V

    :cond_b7
    if-nez v0, :cond_bc

    invoke-virtual {p0}, Lcom/nvshen/chmp4/MainActivity;->M()V

    :cond_bc
    return-void
.end method

.method public onDestroy()V
    .registers 2

    invoke-super {p0}, Landroidx/appcompat/app/c;->onDestroy()V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->a0()V

    return-void
.end method

.method public onPause()V
    .registers 2

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    invoke-super {p0}, Landroidx/fragment/app/d;->onPause()V

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/d;->a0()V

    return-void
.end method

.method protected onResume()V
    .registers 3

    invoke-super {p0}, Landroidx/fragment/app/d;->onResume()V

    invoke-static {}, Lcom/nvshen/chmp4/k;->c()Lcom/nvshen/chmp4/k;

    move-result-object v0

    invoke-virtual {v0}, Lcom/nvshen/chmp4/k;->b()Landroid/os/IBinder;

    invoke-static {}, Lcom/nvshen/chmp4/d;->B()Lcom/nvshen/chmp4/d;

    move-result-object v0

    const-string/jumbo v1, "crashReport"

    invoke-virtual {v0, v1}, Lcom/nvshen/chmp4/d;->l(Ljava/lang/String;)I

    return-void
.end method
