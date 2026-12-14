package defpackage;

import android.content.Context;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import com.getmaya.android.ui.UnlockActivity;

/* JADX INFO: renamed from: io, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5066io extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5066io(C5601ko c5601ko, boolean z) {
        super(0);
        this.P = 0;
        this.R = c5601ko;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C5601ko c5601ko = (C5601ko) this.R;
                c5601ko.a = this.Q;
                InterfaceC0035Ai0 interfaceC0035Ai0 = c5601ko.c;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                return UG2.a;
            case 1:
                if (this.Q) {
                    ((C0335Df0) this.R).b();
                }
                return UG2.a;
            case 2:
                boolean z = true;
                if (!this.Q) {
                    C5731lH2 c5731lH2 = UnlockActivity.P;
                    EnumC8410vH2 enumC8410vH2C = C5731lH2.c(((C3937eb1) this.R).a);
                    if (enumC8410vH2C == null || !enumC8410vH2C.a()) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                boolean z2 = this.Q;
                Context context = (Context) this.R;
                if (z2) {
                    C1281Mi.a.d(context, "permissions");
                } else {
                    boolean z3 = MayaVoiceInteractionService.O;
                    T03.j(context);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5066io(boolean z, Object obj, int i) {
        super(0);
        this.P = i;
        this.Q = z;
        this.R = obj;
    }
}
