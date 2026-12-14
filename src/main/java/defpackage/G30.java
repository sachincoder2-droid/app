package defpackage;

import android.graphics.Rect;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Set;
import org.tensorflow.lite.Interpreter;

/* JADX INFO: loaded from: classes.dex */
public final class G30 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ G30(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                Interpreter interpreter = (Interpreter) this.b;
                Integer numValueOf = Integer.valueOf(H30.b(iIntValue, interpreter.getInputTensor(iIntValue).name()));
                int iIntValue2 = ((Number) obj2).intValue();
                return B52.c(numValueOf, Integer.valueOf(H30.b(iIntValue2, interpreter.getInputTensor(iIntValue2).name())));
            case 1:
                int iIntValue3 = ((Number) obj2).intValue();
                double[] dArr = (double[]) this.b;
                return B52.c(Double.valueOf(dArr[iIntValue3]), Double.valueOf(dArr[((Number) obj).intValue()]));
            case 2:
                HashMap map = (HashMap) this.b;
                return B52.c((Comparable) map.get((String) obj2), (Comparable) map.get((String) obj));
            case 3:
                C3644dV0 c3644dV0 = (C3644dV0) this.b;
                return B52.c(Integer.valueOf(C3644dV0.a(c3644dV0, (C1109Kq2) obj)), Integer.valueOf(C3644dV0.a(c3644dV0, (C1109Kq2) obj2)));
            case 4:
                ((MayaAccessibilityService) this.b).getClass();
                Rect rectD = MayaAccessibilityService.d((AccessibilityNodeInfo) obj);
                int i = Reader.READ_DONE;
                Integer numValueOf2 = Integer.valueOf(rectD != null ? rectD.top : Integer.MAX_VALUE);
                Rect rectD2 = MayaAccessibilityService.d((AccessibilityNodeInfo) obj2);
                if (rectD2 != null) {
                    i = rectD2.top;
                }
                return B52.c(numValueOf2, Integer.valueOf(i));
            case 5:
                String str = ((C0854If) obj2).a;
                Set set = (Set) this.b;
                return B52.c(Boolean.valueOf(set.contains(str)), Boolean.valueOf(set.contains(((C0854If) obj).a)));
            case 6:
                int iIntValue4 = ((Number) obj).intValue();
                ArrayList arrayList = (ArrayList) this.b;
                return B52.c((Long) arrayList.get(iIntValue4), (Long) arrayList.get(((Number) obj2).intValue()));
            case 7:
                InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) this.b;
                Double d = (Double) interfaceC0139Bi0.k((String) obj2);
                Double dValueOf = Double.valueOf(d != null ? d.doubleValue() : 0.0d);
                Double d2 = (Double) interfaceC0139Bi0.k((String) obj);
                return B52.c(dValueOf, Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d));
            case 8:
                long jLongValue = ((Number) obj).longValue();
                C1911Sj1 c1911Sj1 = (C1911Sj1) this.b;
                return B52.c(Integer.valueOf(c1911Sj1.b(jLongValue)), Integer.valueOf(c1911Sj1.b(((Number) obj2).longValue())));
            case 9:
                ((C2240Vn2) this.b).getClass();
                return B52.c(Long.valueOf(C2240Vn2.g(C2240Vn2.n((C0265Cn2) obj))), Long.valueOf(C2240Vn2.g(C2240Vn2.n((C0265Cn2) obj2))));
            default:
                C9632zr c9632zr = (C9632zr) this.b;
                return B52.c(Integer.valueOf(AbstractC7837t83.c(c9632zr, (C2493Xz) obj2)), Integer.valueOf(AbstractC7837t83.c(c9632zr, (C2493Xz) obj)));
        }
    }
}
