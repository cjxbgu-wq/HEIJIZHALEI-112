.class public final synthetic Lcom/nvshen/chmp4/g;
.super Ljava/lang/Object;

# interfaces
.implements Lcom/nvshen/chmp4/d$h;


# instance fields
.field public final synthetic a:Lcom/nvshen/chmp4/MainActivity;

.field public final synthetic b:Landroid/app/ProgressDialog;

.field public final synthetic c:Lcom/nvshen/chmp4/d;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    const/4 v0, 0x7

    invoke-static {v0}, Lcom/nmmedit/protect/NativeUtil;->classesInit0(I)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/nvshen/chmp4/MainActivity;Landroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;)V
    .registers 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/nvshen/chmp4/g;->a:Lcom/nvshen/chmp4/MainActivity;

    iput-object p2, p0, Lcom/nvshen/chmp4/g;->b:Landroid/app/ProgressDialog;

    iput-object p3, p0, Lcom/nvshen/chmp4/g;->c:Lcom/nvshen/chmp4/d;

    return-void
.end method


# virtual methods
.method public final a(IILjava/lang/String;)V
    .registers 10

    iget-object v0, p0, Lcom/nvshen/chmp4/g;->a:Lcom/nvshen/chmp4/MainActivity;

    iget-object v1, p0, Lcom/nvshen/chmp4/g;->b:Landroid/app/ProgressDialog;

    iget-object v2, p0, Lcom/nvshen/chmp4/g;->c:Lcom/nvshen/chmp4/d;

    move v3, p1

    move v4, p2

    move-object v5, p3

    invoke-static/range {v0 .. v5}, Lcom/nvshen/chmp4/MainActivity;->H(Lcom/nvshen/chmp4/MainActivity;Landroid/app/ProgressDialog;Lcom/nvshen/chmp4/d;IILjava/lang/String;)V

    return-void
.end method
