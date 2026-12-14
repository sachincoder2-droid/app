package defpackage;

import android.view.View;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: wf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8780wf3 {
    public static byte[] a(ArrayDeque arrayDeque, int i) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i) {
            return bArr;
        }
        int length = i - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static final YX1 b(View view) {
        return (YX1) Z42.g(Z42.k(Z42.h(view, C7091qM2.S), C7091qM2.T));
    }

    public static final void c(View view, YX1 yx1) {
        view.setTag(R.id.view_tree_saved_state_registry_owner, yx1);
    }

    public static byte[] d(C1225Lu c1225Lu) throws IOException {
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int iMin = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i = 0;
        while (i < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i);
            byte[] bArr = new byte[iMin2];
            arrayDeque.add(bArr);
            int i2 = 0;
            while (i2 < iMin2) {
                int i3 = c1225Lu.read(bArr, i2, iMin2 - i2);
                if (i3 == -1) {
                    return a(arrayDeque, i);
                }
                i2 += i3;
                i += i3;
            }
            long j = ((long) iMin) * ((long) (iMin < 4096 ? 4 : 2));
            if (j > 2147483647L) {
                iMin = Reader.READ_DONE;
            } else {
                iMin = j < -2147483648L ? Integer.MIN_VALUE : (int) j;
            }
        }
        if (c1225Lu.read() == -1) {
            return a(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static List e(String str, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if (f <= 0.0f) {
            return Collections.singletonList(str);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = AbstractC5868ln2.e0(str, new String[]{"\n"}).iterator();
        while (it.hasNext()) {
            String string = AbstractC5868ln2.s0((String) it.next()).toString();
            if (string.length() == 0) {
                arrayList.add("");
            } else {
                StringBuilder sb = new StringBuilder();
                for (String str2 : new LQ1("\\s+").h(0, string)) {
                    String str3 = sb.length() == 0 ? str2 : ((Object) sb) + " " + str2;
                    if (((Number) interfaceC0139Bi0.k(str3)).floatValue() <= f) {
                        sb = new StringBuilder(str3);
                    } else {
                        if (sb.length() > 0) {
                            arrayList.add(sb.toString());
                        }
                        if (((Number) interfaceC0139Bi0.k(str2)).floatValue() <= f) {
                            sb = new StringBuilder(str2);
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            StringBuilder sb2 = new StringBuilder();
                            int length = str2.length();
                            for (int i = 0; i < length; i++) {
                                char cCharAt = str2.charAt(i);
                                String str4 = sb2.toString() + cCharAt;
                                if (sb2.length() <= 0 || ((Number) interfaceC0139Bi0.k(str4)).floatValue() <= f) {
                                    sb2 = new StringBuilder(str4);
                                } else {
                                    arrayList2.add(sb2.toString());
                                    sb2 = new StringBuilder();
                                    sb2.append(cCharAt);
                                }
                            }
                            arrayList2.add(sb2.toString());
                            AbstractC8159uM.u(AbstractC6552oM.E(arrayList2), arrayList);
                            sb = new StringBuilder((String) AbstractC6552oM.R(arrayList2));
                        }
                    }
                }
                if (sb.length() > 0) {
                    arrayList.add(sb.toString());
                }
            }
        }
        return arrayList.isEmpty() ? Collections.singletonList("") : arrayList;
    }
}
