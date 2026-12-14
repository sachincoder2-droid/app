package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: qd1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7161qd1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7161qd1(int i, OJ1 oj1, int i2) {
        super(1);
        this.P = 2;
        this.Q = i;
        this.S = oj1;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo.isClickable()) {
                    return Boolean.FALSE;
                }
                ((MayaAccessibilityService) this.S).getClass();
                Rect rectD = MayaAccessibilityService.d(accessibilityNodeInfo);
                if (rectD == null) {
                    return Boolean.FALSE;
                }
                double d = rectD.top;
                double d2 = this.Q;
                return Boolean.valueOf(d > 0.1d * d2 && ((double) rectD.height()) > d2 * 0.18d && ((double) rectD.width()) > ((double) this.R) * 0.6d);
            case 1:
                C6447ny1 c6447ny1 = (C6447ny1) obj;
                C0942Jb c0942Jb = c6447ny1.a;
                int iB = c6447ny1.b(this.Q);
                int iB2 = c6447ny1.b(this.R);
                CharSequence charSequence = c0942Jb.e;
                if (iB < 0 || iB > iB2 || iB2 > charSequence.length()) {
                    StringBuilder sbK = AbstractC1329Mu.k(iB, iB2, "start(", ") or end(", ") is out of range [0..");
                    sbK.append(charSequence.length());
                    sbK.append("], or start > end!");
                    throw new IllegalArgumentException(sbK.toString().toString());
                }
                Path path = new Path();
                EA2 ea2 = c0942Jb.d;
                ea2.f.getSelectionPath(iB, iB2, path);
                int i = ea2.h;
                if (i != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i);
                }
                long jA = R73.a(0.0f, c6447ny1.f);
                Matrix matrix = new Matrix();
                matrix.setTranslate(C1935Sp1.e(jA), C1935Sp1.f(jA));
                path.transform(matrix);
                ((C1461Ob) ((InterfaceC0620Fy1) this.S)).a.addPath(path, C1935Sp1.e(0L), C1935Sp1.f(0L));
                return UG2.a;
            default:
                int iIntValue = ((Number) obj).intValue();
                return Boolean.valueOf(((iIntValue >> 6) & 63) == this.Q && (((OJ1) this.S).a[iIntValue & 63] & 7) == this.R);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7161qd1(Object obj, int i, int i2, int i3) {
        super(1);
        this.P = i3;
        this.S = obj;
        this.Q = i;
        this.R = i2;
    }
}
