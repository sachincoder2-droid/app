package defpackage;

import java.util.List;

/* JADX INFO: renamed from: pL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6817pL0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6817pL0(List list, int i, int i2) {
        super(1);
        this.P = i2;
        this.Q = list;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                ((InterfaceC6123mk1) this.Q.get(this.R)).setValue(AbstractC5868ln2.p0(160, (String) obj));
                break;
            case 1:
                ((InterfaceC6123mk1) this.Q.get(this.R)).setValue(AbstractC5868ln2.p0(600, (String) obj));
                break;
            default:
                String str = (String) obj;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q.get(this.R);
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt) || cCharAt == '.') {
                        sb.append(cCharAt);
                    }
                }
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(12, sb.toString()));
                break;
        }
        return UG2.a;
    }
}
