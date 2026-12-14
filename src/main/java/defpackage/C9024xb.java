package defpackage;

import java.io.File;

/* JADX INFO: renamed from: xb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9024xb extends AbstractC1386Ni0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int W = 1;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9024xb(WU wu, File file) {
        super(1, PU0.class, "step", "invokeSuspend$step(Lkotlinx/coroutines/CoroutineScope;Ljava/io/File;Ljava/lang/String;)V", 0);
        this.X = file;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.W) {
            case 0:
                float[] fArr = ((C7672sY0) obj).a;
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) ((ZL0) this.X).e0.getValue();
                if (interfaceC7876tI0 != null) {
                    if (!interfaceC7876tI0.J()) {
                        interfaceC7876tI0 = null;
                    }
                    if (interfaceC7876tI0 != null) {
                        interfaceC7876tI0.L(fArr);
                    }
                }
                break;
            default:
                C1056Kd1.x((File) this.X, (String) obj);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9024xb(ZL0 zl0) {
        super(1, PU0.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.X = zl0;
    }
}
