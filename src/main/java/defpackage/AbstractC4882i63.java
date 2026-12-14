package defpackage;

import android.text.Spanned;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: i63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4882i63 implements InterfaceC4343g60 {
    public static final C8932xE0 O = new C8932xE0(2);
    public static C6986pz0 P;

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int a(int i, String str) {
        C6748p50 c6748p50A;
        int spanEnd;
        Integer num = null;
        if (C6748p50.c()) {
            c6748p50A = C6748p50.a();
            if (c6748p50A.b() != 1) {
                c6748p50A = null;
            }
        } else {
            c6748p50A = null;
        }
        if (c6748p50A != null) {
            C7398rW2 c7398rW2 = c6748p50A.e.b;
            c7398rW2.getClass();
            if (i < 0 || i >= str.length()) {
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                C4657hG2[] c4657hG2Arr = (C4657hG2[]) spanned.getSpans(i, i + 1, C4657hG2.class);
                if (c4657hG2Arr.length > 0) {
                    spanEnd = spanned.getSpanEnd(c4657hG2Arr[0]);
                } else {
                    spanEnd = ((B50) c7398rW2.I(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Reader.READ_DONE, true, new B50(i))).Q;
                }
            } else {
                spanEnd = ((B50) c7398rW2.I(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Reader.READ_DONE, true, new B50(i))).Q;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int c(int i, String str) {
        C6748p50 c6748p50A;
        int spanStart;
        Integer num = null;
        if (C6748p50.c()) {
            c6748p50A = C6748p50.a();
            if (c6748p50A.b() != 1) {
                c6748p50A = null;
            }
        } else {
            c6748p50A = null;
        }
        if (c6748p50A != null) {
            int iMax = Math.max(0, i - 1);
            C7398rW2 c7398rW2 = c6748p50A.e.b;
            c7398rW2.getClass();
            if (iMax < 0 || iMax >= str.length()) {
                spanStart = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                C4657hG2[] c4657hG2Arr = (C4657hG2[]) spanned.getSpans(iMax, iMax + 1, C4657hG2.class);
                if (c4657hG2Arr.length > 0) {
                    spanStart = spanned.getSpanStart(c4657hG2Arr[0]);
                } else {
                    spanStart = ((B50) c7398rW2.I(str, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Reader.READ_DONE, true, new B50(iMax))).P;
                }
            } else {
                spanStart = ((B50) c7398rW2.I(str, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Reader.READ_DONE, true, new B50(iMax))).P;
            }
            Integer numValueOf = Integer.valueOf(spanStart);
            if (spanStart != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static String d(List list, List list2) {
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.s0((String) it.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        List listJ0 = AbstractC6552oM.j0(AbstractC6552oM.C(arrayList2));
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC5868ln2.s0((String) it2.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            String str = (String) obj2;
            if (str.length() > 0 && !listJ0.contains(str)) {
                arrayList4.add(obj2);
            }
        }
        List listJ1 = AbstractC6552oM.j0(AbstractC6552oM.C(arrayList4));
        return AbstractC6079mb1.e("email:", AbstractC6552oM.Q(listJ0, ",", null, null, null, 62), listJ1.isEmpty() ? "" : " cc:".concat(AbstractC6552oM.Q(listJ1, ",", null, null, null, 62)));
    }
}
