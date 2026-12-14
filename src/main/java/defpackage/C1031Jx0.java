package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: renamed from: Jx0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1031Jx0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ S72 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1031Jx0(int i, int i2, InterfaceC6123mk1 interfaceC6123mk1, S72 s72) {
        super(0);
        this.P = i2;
        this.Q = i;
        this.R = interfaceC6123mk1;
        this.S = s72;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() throws JSONException {
        switch (this.P) {
            case 0:
                int i = this.Q;
                if (i > 0) {
                    InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                    ArrayList arrayList = new ArrayList((List) interfaceC6123mk1.getValue());
                    arrayList.add(i - 1, arrayList.remove(i));
                    AbstractC5297jf3.d(this.S, interfaceC6123mk1, arrayList);
                }
                break;
            case 1:
                InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                int iF = AbstractC6820pM.f((List) interfaceC6123mk2.getValue());
                int i2 = this.Q;
                if (i2 < iF) {
                    ArrayList arrayList2 = new ArrayList((List) interfaceC6123mk2.getValue());
                    arrayList2.add(i2 + 1, arrayList2.remove(i2));
                    AbstractC5297jf3.d(this.S, interfaceC6123mk2, arrayList2);
                }
                break;
            case 2:
                int i3 = this.Q;
                if (i3 > 0) {
                    InterfaceC6123mk1 interfaceC6123mk3 = this.R;
                    ArrayList arrayList3 = new ArrayList((List) interfaceC6123mk3.getValue());
                    arrayList3.add(i3 - 1, arrayList3.remove(i3));
                    D63.f(this.S, interfaceC6123mk3, arrayList3);
                }
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk4 = this.R;
                int iF2 = AbstractC6820pM.f((List) interfaceC6123mk4.getValue());
                int i4 = this.Q;
                if (i4 < iF2) {
                    ArrayList arrayList4 = new ArrayList((List) interfaceC6123mk4.getValue());
                    arrayList4.add(i4 + 1, arrayList4.remove(i4));
                    D63.f(this.S, interfaceC6123mk4, arrayList4);
                }
                break;
        }
        return UG2.a;
    }
}
