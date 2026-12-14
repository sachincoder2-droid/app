package defpackage;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: y90, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9179y90 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC6289nN0 Q;
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9179y90(InterfaceC6289nN0 interfaceC6289nN0, Context context, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC6289nN0;
        this.R = context;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                final Context context = this.R;
                final InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                final int i = 0;
                InterfaceC5485kN0 interfaceC5485kN0 = new InterfaceC5485kN0() { // from class: x90
                    @Override // defpackage.InterfaceC5485kN0
                    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
                        Context context2 = context;
                        InterfaceC6123mk1 interfaceC6123mk2 = interfaceC6123mk1;
                        switch (i) {
                            case 0:
                                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                                    int i2 = M90.b;
                                    if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                                        interfaceC6123mk2.setValue(Boolean.valueOf(AbstractC4986iW.d(context2, "android.permission.CAMERA") == 0));
                                    }
                                }
                                break;
                            default:
                                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                                    ExecutorService executorService = S32.b;
                                    if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                                        interfaceC6123mk2.setValue(Boolean.valueOf(AbstractC4986iW.d(context2, "android.permission.CAMERA") == 0));
                                    }
                                }
                                break;
                        }
                    }
                };
                InterfaceC6289nN0 interfaceC6289nN0 = this.Q;
                interfaceC6289nN0.f().a(interfaceC5485kN0);
                return new C4317g1(interfaceC6289nN0, interfaceC5485kN0, 3);
            default:
                final Context context2 = this.R;
                final InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                final int i2 = 1;
                InterfaceC5485kN0 interfaceC5485kN1 = new InterfaceC5485kN0() { // from class: x90
                    @Override // defpackage.InterfaceC5485kN0
                    public final void w(InterfaceC6289nN0 interfaceC6289nN1, EnumC3077bN0 enumC3077bN0) {
                        Context context3 = context2;
                        InterfaceC6123mk1 interfaceC6123mk3 = interfaceC6123mk2;
                        switch (i2) {
                            case 0:
                                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                                    int i3 = M90.b;
                                    if (!((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                                        interfaceC6123mk3.setValue(Boolean.valueOf(AbstractC4986iW.d(context3, "android.permission.CAMERA") == 0));
                                    }
                                }
                                break;
                            default:
                                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                                    ExecutorService executorService = S32.b;
                                    if (!((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
                                        interfaceC6123mk3.setValue(Boolean.valueOf(AbstractC4986iW.d(context3, "android.permission.CAMERA") == 0));
                                    }
                                }
                                break;
                        }
                    }
                };
                InterfaceC6289nN0 interfaceC6289nN1 = this.Q;
                interfaceC6289nN1.f().a(interfaceC5485kN1);
                return new C4317g1(interfaceC6289nN1, interfaceC5485kN1, 9);
        }
    }
}
