package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* JADX INFO: renamed from: lN2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5755lN2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5755lN2(boolean z, boolean z2, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, int i) {
        super(0);
        this.P = i;
        this.Q = z;
        this.R = z2;
        this.S = interfaceC6123mk1;
        this.T = context;
        this.U = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.U;
        Context context = this.T;
        boolean z = this.R;
        InterfaceC6123mk1 interfaceC6123mk2 = this.S;
        boolean z2 = this.Q;
        switch (this.P) {
            case 0:
                if (!z2) {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                } else if (!z) {
                    AbstractC6827pN2.n(interfaceC6123mk1, context, true);
                }
                break;
            default:
                if (!z2) {
                    ArrayList arrayList = AbstractC6827pN2.a;
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                } else if (!z) {
                    AbstractC6827pN2.n(interfaceC6123mk1, context, true);
                }
                break;
        }
        return ug2;
    }
}
