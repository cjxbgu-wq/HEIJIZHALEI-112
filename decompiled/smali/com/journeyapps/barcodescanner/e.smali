.class public Lcom/journeyapps/barcodescanner/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final o:Ljava/lang/String; = "e"

.field private static p:I = 0xfa


# instance fields
.field private a:Landroid/app/Activity;

.field private b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

.field private c:I

.field private d:Z

.field private e:Z

.field private f:Ljava/lang/String;

.field private g:Z

.field private h:Ll1/h;

.field private i:Ll1/e;

.field private j:Landroid/os/Handler;

.field private k:Z

.field private l:Lp2/a;

.field private final m:Lcom/journeyapps/barcodescanner/a$f;

.field private n:Z


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;)V
    .registers 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/journeyapps/barcodescanner/e;->c:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->d:Z

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/journeyapps/barcodescanner/e;->e:Z

    const-string/jumbo v1, ""

    iput-object v1, p0, Lcom/journeyapps/barcodescanner/e;->f:Ljava/lang/String;

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->g:Z

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->k:Z

    new-instance v1, Lcom/journeyapps/barcodescanner/e$a;

    invoke-direct {v1, p0}, Lcom/journeyapps/barcodescanner/e$a;-><init>(Lcom/journeyapps/barcodescanner/e;)V

    iput-object v1, p0, Lcom/journeyapps/barcodescanner/e;->l:Lp2/a;

    new-instance v1, Lcom/journeyapps/barcodescanner/e$b;

    invoke-direct {v1, p0}, Lcom/journeyapps/barcodescanner/e$b;-><init>(Lcom/journeyapps/barcodescanner/e;)V

    iput-object v1, p0, Lcom/journeyapps/barcodescanner/e;->m:Lcom/journeyapps/barcodescanner/a$f;

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->n:Z

    iput-object p1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {p2}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->getBarcodeView()Lcom/journeyapps/barcodescanner/BarcodeView;

    move-result-object p2

    invoke-virtual {p2, v1}, Lcom/journeyapps/barcodescanner/a;->i(Lcom/journeyapps/barcodescanner/a$f;)V

    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, Lcom/journeyapps/barcodescanner/e;->j:Landroid/os/Handler;

    new-instance p2, Ll1/h;

    new-instance v0, Lp2/f;

    invoke-direct {v0, p0}, Lp2/f;-><init>(Lcom/journeyapps/barcodescanner/e;)V

    invoke-direct {p2, p1, v0}, Ll1/h;-><init>(Landroid/content/Context;Ljava/lang/Runnable;)V

    iput-object p2, p0, Lcom/journeyapps/barcodescanner/e;->h:Ll1/h;

    new-instance p2, Ll1/e;

    invoke-direct {p2, p1}, Ll1/e;-><init>(Landroid/app/Activity;)V

    iput-object p2, p0, Lcom/journeyapps/barcodescanner/e;->i:Ll1/e;

    return-void
.end method

.method public static A(Lp2/c;Ljava/lang/String;)Landroid/content/Intent;
    .registers 7

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "com.google.zxing.client.android.SCAN"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/high16 v1, 0x80000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0}, Lp2/c;->toString()Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v2, "SCAN_RESULT"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0}, Lp2/c;->a()Lg1/a;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v2, "SCAN_RESULT_FORMAT"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0}, Lp2/c;->c()[B

    move-result-object v1

    if-eqz v1, :cond_34

    array-length v2, v1

    if-lez v2, :cond_34

    const-string/jumbo v2, "SCAN_RESULT_BYTES"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    :cond_34
    invoke-virtual {p0}, Lp2/c;->d()Ljava/util/Map;

    move-result-object p0

    if-eqz p0, :cond_a9

    sget-object v1, Lg1/r;->i:Lg1/r;

    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_50

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string/jumbo v2, "SCAN_RESULT_UPC_EAN_EXTENSION"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_50
    sget-object v1, Lg1/r;->c:Lg1/r;

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    if-eqz v1, :cond_64

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    const-string/jumbo v2, "SCAN_RESULT_ORIENTATION"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    :cond_64
    sget-object v1, Lg1/r;->e:Lg1/r;

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_74

    const-string/jumbo v2, "SCAN_RESULT_ERROR_CORRECTION_LEVEL"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_74
    sget-object v1, Lg1/r;->d:Lg1/r;

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    if-eqz p0, :cond_a9

    const/4 v1, 0x0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_83
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v4, "SCAN_RESULT_BYTE_SEGMENTS_"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[B)Landroid/content/Intent;

    add-int/lit8 v1, v1, 0x1

    goto/32 :goto_83

    :cond_a9
    if-eqz p1, :cond_b0

    const-string p0, "SCAN_RESULT_IMAGE_PATH"

    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_b0
    return-object v0
.end method

.method private D()V
    .registers 4

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "com.google.zxing.client.android.SCAN"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string/jumbo v1, "MISSING_CAMERA_PERMISSION"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    iget-object v1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    return-void
.end method

.method public static synthetic a(Lcom/journeyapps/barcodescanner/e;)V
    .registers 1

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->s()V

    return-void
.end method

.method public static synthetic b(Lcom/journeyapps/barcodescanner/e;Landroid/content/DialogInterface;I)V
    .registers 3

    invoke-direct {p0, p1, p2}, Lcom/journeyapps/barcodescanner/e;->q(Landroid/content/DialogInterface;I)V

    return-void
.end method

.method public static synthetic c(Lcom/journeyapps/barcodescanner/e;Landroid/content/DialogInterface;)V
    .registers 2

    invoke-direct {p0, p1}, Lcom/journeyapps/barcodescanner/e;->r(Landroid/content/DialogInterface;)V

    return-void
.end method

.method static synthetic d(Lcom/journeyapps/barcodescanner/e;)Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;
    .registers 1

    iget-object p0, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    return-object p0
.end method

.method static synthetic e(Lcom/journeyapps/barcodescanner/e;)Ll1/e;
    .registers 1

    iget-object p0, p0, Lcom/journeyapps/barcodescanner/e;->i:Ll1/e;

    return-object p0
.end method

.method static synthetic f(Lcom/journeyapps/barcodescanner/e;)Landroid/os/Handler;
    .registers 1

    iget-object p0, p0, Lcom/journeyapps/barcodescanner/e;->j:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic g(Lcom/journeyapps/barcodescanner/e;)Landroid/app/Activity;
    .registers 1

    iget-object p0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic h(Lcom/journeyapps/barcodescanner/e;)Z
    .registers 1

    iget-boolean p0, p0, Lcom/journeyapps/barcodescanner/e;->k:Z

    return p0
.end method

.method static synthetic i()Ljava/lang/String;
    .registers 1

    sget-object v0, Lcom/journeyapps/barcodescanner/e;->o:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic j(Lcom/journeyapps/barcodescanner/e;)V
    .registers 1

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->n()V

    return-void
.end method

.method private n()V
    .registers 2

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method private o(Lp2/c;)Ljava/lang/String;
    .registers 6

    iget-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->d:Z

    if-eqz v0, :cond_46

    invoke-virtual {p1}, Lp2/c;->b()Landroid/graphics/Bitmap;

    move-result-object p1

    :try_start_8
    const-string/jumbo v0, "barcodeimage"

    const-string/jumbo v1, ".jpg"

    iget-object v2, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-virtual {v2}, Landroid/app/Activity;->getCacheDir()Ljava/io/File;

    move-result-object v2

    invoke-static {v0, v1, v2}, Ljava/io/File;->createTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;

    move-result-object v0

    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    sget-object v2, Landroid/graphics/Bitmap$CompressFormat;->JPEG:Landroid/graphics/Bitmap$CompressFormat;

    const/16 v3, 0x64

    invoke-virtual {p1, v2, v3, v1}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1
    :try_end_2b
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_2b} :catch_2e

    goto/32 :goto_47

    :catch_2e
    move-exception p1

    sget-object v0, Lcom/journeyapps/barcodescanner/e;->o:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string/jumbo v2, "Unable to create temporary file and store bitmap! "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_46
    const/4 p1, 0x0

    :goto_47
    return-object p1
.end method

.method private synthetic q(Landroid/content/DialogInterface;I)V
    .registers 3

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->n()V

    return-void
.end method

.method private synthetic r(Landroid/content/DialogInterface;)V
    .registers 2

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->n()V

    return-void
.end method

.method private synthetic s()V
    .registers 3

    sget-object v0, Lcom/journeyapps/barcodescanner/e;->o:Ljava/lang/String;

    const-string/jumbo v1, "Finishing due to inactivity"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->n()V

    return-void
.end method

.method private z()V
    .registers 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0x17
    .end annotation

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    const-string/jumbo v1, "android.permission.CAMERA"

    invoke-static {v0, v1}, Lo/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_13

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {v0}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->g()V

    goto/32 :goto_25

    :cond_13
    iget-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->n:Z

    if-nez v0, :cond_25

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    sget v2, Lcom/journeyapps/barcodescanner/e;->p:I

    invoke-static {v0, v1, v2}, Ln/a;->h(Landroid/app/Activity;[Ljava/lang/String;I)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->n:Z

    :cond_25
    :goto_25
    return-void
.end method


# virtual methods
.method protected B(Lp2/c;)V
    .registers 4

    invoke-direct {p0, p1}, Lcom/journeyapps/barcodescanner/e;->o(Lp2/c;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/journeyapps/barcodescanner/e;->A(Lp2/c;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    const/4 v1, -0x1

    invoke-virtual {v0, v1, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Lcom/journeyapps/barcodescanner/e;->k()V

    return-void
.end method

.method protected C()V
    .registers 4

    new-instance v0, Landroid/content/Intent;

    const-string/jumbo v1, "com.google.zxing.client.android.SCAN"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string/jumbo v1, "TIMEOUT"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    iget-object v1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    invoke-virtual {p0}, Lcom/journeyapps/barcodescanner/e;->k()V

    return-void
.end method

.method public E(ZLjava/lang/String;)V
    .registers 3

    iput-boolean p1, p0, Lcom/journeyapps/barcodescanner/e;->e:Z

    if-eqz p2, :cond_7

    goto/32 :goto_9

    :cond_7
    const-string p2, ""

    :goto_9
    iput-object p2, p0, Lcom/journeyapps/barcodescanner/e;->f:Ljava/lang/String;

    return-void
.end method

.method protected k()V
    .registers 2

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {v0}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->getBarcodeView()Lcom/journeyapps/barcodescanner/BarcodeView;

    move-result-object v0

    invoke-virtual {v0}, Lcom/journeyapps/barcodescanner/a;->s()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->n()V

    goto/32 :goto_15

    :cond_12
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->k:Z

    :goto_15
    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {v0}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->e()V

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->h:Ll1/h;

    invoke-virtual {v0}, Ll1/h;->d()V

    return-void
.end method

.method public l()V
    .registers 3

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    iget-object v1, p0, Lcom/journeyapps/barcodescanner/e;->l:Lp2/a;

    invoke-virtual {v0, v1}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->b(Lp2/a;)V

    return-void
.end method

.method protected m(Ljava/lang/String;)V
    .registers 5

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_4b

    iget-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->g:Z

    if-nez v0, :cond_4b

    iget-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->k:Z

    if-eqz v0, :cond_13

    goto/32 :goto_4b

    :cond_13
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_21

    iget-object p1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    sget v0, Ll1/n;->c:I

    invoke-virtual {p1, v0}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object p1

    :cond_21
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    sget v2, Ll1/n;->a:I

    invoke-virtual {v1, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    sget p1, Ll1/n;->b:I

    new-instance v1, Lp2/e;

    invoke-direct {v1, p0}, Lp2/e;-><init>(Lcom/journeyapps/barcodescanner/e;)V

    invoke-virtual {v0, p1, v1}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    new-instance p1, Lp2/d;

    invoke-direct {p1, p0}, Lp2/d;-><init>(Lcom/journeyapps/barcodescanner/e;)V

    invoke-virtual {v0, p1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->show()Landroid/app/AlertDialog;

    :cond_4b
    :goto_4b
    return-void
.end method

.method public p(Landroid/content/Intent;Landroid/os/Bundle;)V
    .registers 9

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const/16 v1, 0x80

    invoke-virtual {v0, v1}, Landroid/view/Window;->addFlags(I)V

    if-eqz p2, :cond_17

    const/4 v0, -0x1

    const-string/jumbo v1, "SAVED_ORIENTATION_LOCK"

    invoke-virtual {p2, v1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result p2

    iput p2, p0, Lcom/journeyapps/barcodescanner/e;->c:I

    :cond_17
    if-eqz p1, :cond_7d

    const-string p2, "SCAN_ORIENTATION_LOCKED"

    const/4 v0, 0x1

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p2

    if-eqz p2, :cond_25

    invoke-virtual {p0}, Lcom/journeyapps/barcodescanner/e;->t()V

    :cond_25
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p2

    const-string/jumbo v1, "com.google.zxing.client.android.SCAN"

    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_37

    iget-object p2, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {p2, p1}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->d(Landroid/content/Intent;)V

    :cond_37
    const-string p2, "BEEP_ENABLED"

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p2

    const/4 v1, 0x0

    if-nez p2, :cond_45

    iget-object p2, p0, Lcom/journeyapps/barcodescanner/e;->i:Ll1/e;

    invoke-virtual {p2, v1}, Ll1/e;->g(Z)V

    :cond_45
    const-string p2, "SHOW_MISSING_CAMERA_PERMISSION_DIALOG"

    invoke-virtual {p1, p2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5b

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p2

    const-string/jumbo v2, "MISSING_CAMERA_PERMISSION_DIALOG_MESSAGE"

    invoke-virtual {p1, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, p2, v2}, Lcom/journeyapps/barcodescanner/e;->E(ZLjava/lang/String;)V

    :cond_5b
    const-string p2, "TIMEOUT"

    invoke-virtual {p1, p2}, Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_73

    iget-object v2, p0, Lcom/journeyapps/barcodescanner/e;->j:Landroid/os/Handler;

    new-instance v3, Lcom/journeyapps/barcodescanner/c;

    invoke-direct {v3, p0}, Lcom/journeyapps/barcodescanner/c;-><init>(Lcom/journeyapps/barcodescanner/e;)V

    const-wide/16 v4, 0x0

    invoke-virtual {p1, p2, v4, v5}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    move-result-wide v4

    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_73
    const-string p2, "BARCODE_IMAGE_ENABLED"

    invoke-virtual {p1, p2, v1}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p1

    if-eqz p1, :cond_7d

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->d:Z

    :cond_7d
    return-void
.end method

.method protected t()V
    .registers 6

    iget v0, p0, Lcom/journeyapps/barcodescanner/e;->c:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_42

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Display;->getRotation()I

    move-result v0

    iget-object v1, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    invoke-virtual {v1}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v1, v2, :cond_30

    if-eqz v0, :cond_40

    if-ne v0, v4, :cond_2b

    goto/32 :goto_40

    :cond_2b
    const/16 v3, 0x8

    goto/32 :goto_40

    :cond_30
    if-ne v1, v4, :cond_40

    if-eqz v0, :cond_3f

    const/4 v1, 0x3

    if-ne v0, v1, :cond_3a

    goto/32 :goto_3f

    :cond_3a
    const/16 v3, 0x9

    goto/32 :goto_40

    :cond_3f
    :goto_3f
    move v3, v4

    :cond_40
    :goto_40
    iput v3, p0, Lcom/journeyapps/barcodescanner/e;->c:I

    :cond_42
    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->a:Landroid/app/Activity;

    iget v1, p0, Lcom/journeyapps/barcodescanner/e;->c:I

    invoke-virtual {v0, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    return-void
.end method

.method public u()V
    .registers 3

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/journeyapps/barcodescanner/e;->g:Z

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->h:Ll1/h;

    invoke-virtual {v0}, Ll1/h;->d()V

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->j:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    return-void
.end method

.method public v()V
    .registers 2

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->h:Ll1/h;

    invoke-virtual {v0}, Ll1/h;->d()V

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {v0}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->f()V

    return-void
.end method

.method public w(I[Ljava/lang/String;[I)V
    .registers 4

    sget p2, Lcom/journeyapps/barcodescanner/e;->p:I

    if-ne p1, p2, :cond_26

    array-length p1, p3

    if-lez p1, :cond_14

    const/4 p1, 0x0

    aget p1, p3, p1

    if-nez p1, :cond_14

    iget-object p1, p0, Lcom/journeyapps/barcodescanner/e;->b:Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;

    invoke-virtual {p1}, Lcom/journeyapps/barcodescanner/DecoratedBarcodeView;->g()V

    goto/32 :goto_26

    :cond_14
    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->D()V

    iget-boolean p1, p0, Lcom/journeyapps/barcodescanner/e;->e:Z

    if-eqz p1, :cond_23

    iget-object p1, p0, Lcom/journeyapps/barcodescanner/e;->f:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/journeyapps/barcodescanner/e;->m(Ljava/lang/String;)V

    goto/32 :goto_26

    :cond_23
    invoke-virtual {p0}, Lcom/journeyapps/barcodescanner/e;->k()V

    :cond_26
    :goto_26
    return-void
.end method

.method public x()V
    .registers 2

    invoke-direct {p0}, Lcom/journeyapps/barcodescanner/e;->z()V

    iget-object v0, p0, Lcom/journeyapps/barcodescanner/e;->h:Ll1/h;

    invoke-virtual {v0}, Ll1/h;->h()V

    return-void
.end method

.method public y(Landroid/os/Bundle;)V
    .registers 4

    iget v0, p0, Lcom/journeyapps/barcodescanner/e;->c:I

    const-string/jumbo v1, "SAVED_ORIENTATION_LOCK"

    invoke-virtual {p1, v1, v0}, Landroid/os/Bundle;->putInt(Ljava/lang/String;I)V

    return-void
.end method
