.class public Lcom/nvshen/chmp4/MyApplication;
.super Landroid/app/Application;


# instance fields
.field private b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/16 v0, 0x28

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .registers 2

    iput-object p1, p0, Lcom/nvshen/chmp4/MyApplication;->b:Ljava/lang/String;

    return-void
.end method

.method public onCreate()V
    .registers 2

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    const-string/jumbo v0, "Harvey"

    invoke-virtual {p0, v0}, Lcom/nvshen/chmp4/MyApplication;->a(Ljava/lang/String;)V

    invoke-static {p0}, Lk2/o;->b(Landroid/app/Application;)V

    return-void
.end method
