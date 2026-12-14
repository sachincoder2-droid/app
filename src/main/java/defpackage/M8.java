package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class M8 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ int Q;
    public final /* synthetic */ float R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M8(C8590vy1 c8590vy1, int[] iArr, int i, float f, C2353Wq[] c2353WqArr) {
        super(1);
        this.S = c8590vy1;
        this.T = iArr;
        this.Q = i;
        this.R = f;
        this.U = c2353WqArr;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        float f;
        C2353Wq c2353Wq;
        switch (this.P) {
            case 0:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                List list = (List) this.S;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    List list2 = (List) list.get(i2);
                    int size2 = list2.size();
                    int[] iArr = new int[size2];
                    int i3 = 0;
                    while (true) {
                        InterfaceC3145bd1 interfaceC3145bd1 = (InterfaceC3145bd1) this.U;
                        if (i3 < size2) {
                            iArr[i3] = ((AbstractC4380gE1) list2.get(i3)).O + (i3 < AbstractC6820pM.f(list2) ? interfaceC3145bd1.V(this.R) : 0);
                            i3++;
                        } else {
                            Rg3 rg3 = AbstractC8255ui.b;
                            int[] iArr2 = new int[size2];
                            for (int i4 = 0; i4 < size2; i4++) {
                                iArr2[i4] = 0;
                            }
                            rg3.j(interfaceC3145bd1, this.Q, iArr, interfaceC3145bd1.getLayoutDirection(), iArr2);
                            int size3 = list2.size();
                            for (int i5 = 0; i5 < size3; i5++) {
                                AbstractC4112fE1.d(abstractC4112fE1, (AbstractC4380gE1) list2.get(i5), iArr2[i5], ((Number) ((List) this.T).get(i2)).intValue());
                            }
                        }
                    }
                }
                break;
            default:
                QU1 qu1 = (QU1) obj;
                long jLongValue = ((Number) ((InterfaceC2232Vl2) this.S).getValue()).longValue();
                if (jLongValue >= 0) {
                    int i6 = this.Q;
                    if (i6 >= 0) {
                        int[] iArr3 = (int[]) this.T;
                        if (i6 <= iArr3.length - 1) {
                            i = iArr3[i6];
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 0;
                    }
                    f = (jLongValue - ((long) i)) / 520;
                    if (f <= 0.0f) {
                        f = 0.0f;
                    } else if (f >= 1.0f) {
                        f = 1.0f;
                    }
                } else {
                    f = 1.0f;
                }
                qu1.b(f);
                float f2 = 1.0f - f;
                qu1.v(this.R * f2);
                if (f >= 1.0f || Build.VERSION.SDK_INT < 31) {
                    c2353Wq = null;
                } else {
                    C2353Wq[] c2353WqArr = (C2353Wq[]) this.U;
                    c2353Wq = c2353WqArr[AbstractC9316yf3.i((int) (f2 * (c2353WqArr.length - 1)), 0, c2353WqArr.length - 1)];
                }
                qu1.g(c2353Wq);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M8(ArrayList arrayList, InterfaceC3145bd1 interfaceC3145bd1, float f, int i, ArrayList arrayList2) {
        super(1);
        this.S = arrayList;
        this.U = interfaceC3145bd1;
        this.R = f;
        this.Q = i;
        this.T = arrayList2;
    }
}
