.class final Lk2/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# instance fields
.field private final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .registers 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lk2/e;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .registers 7

    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, -0x1

    sparse-switch v0, :sswitch_data_52

    goto/32 :goto_40

    :sswitch_13
    const-string/jumbo v0, "enqueueToast"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1f

    goto/32 :goto_40

    :cond_1f
    const/4 v2, 0x2

    goto/32 :goto_40

    :sswitch_23
    const-string/jumbo v0, "enqueueToastEx"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2f

    goto/32 :goto_40

    :cond_2f
    const/4 v2, 0x1

    goto/32 :goto_40

    :sswitch_33
    const-string/jumbo v0, "cancelToast"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3f

    goto/32 :goto_40

    :cond_3f
    move v2, v1

    :goto_40
    packed-switch v2, :pswitch_data_60

    goto/32 :goto_4a

    :pswitch_46
    const-string p1, "android"

    aput-object p1, p3, v1

    :goto_4a
    iget-object p1, p0, Lk2/e;->a:Ljava/lang/Object;

    invoke-virtual {p2, p1, p3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    nop

    :sswitch_data_52
    .sparse-switch
        -0x5e4a8c33 -> :sswitch_33
        0x49566212 -> :sswitch_23
        0x75499cff -> :sswitch_13
    .end sparse-switch

    :pswitch_data_60
    .packed-switch 0x0
        :pswitch_46
        :pswitch_46
        :pswitch_46
    .end packed-switch
.end method
