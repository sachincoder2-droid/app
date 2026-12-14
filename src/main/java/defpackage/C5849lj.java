package defpackage;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: renamed from: lj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5849lj implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ C5849lj(int i, int i2) {
        this.a = i2;
        this.b = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                int iIntValue = num.intValue();
                int i = this.b;
                int iAbs = Math.abs(iIntValue - i) - Math.abs(num2.intValue() - i);
                return (int) (iAbs == 0 ? Math.signum(num.intValue() - num2.intValue()) : Math.signum(iAbs));
            default:
                int iA = AbstractC2504Yb2.a((Size) obj);
                int i2 = this.b;
                return Math.abs(iA - i2) - Math.abs(AbstractC2504Yb2.a((Size) obj2) - i2);
        }
    }
}
