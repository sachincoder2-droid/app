package defpackage;

import android.view.View;
import com.getmaya.android.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: xf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9048xf3 {
    public static final XW2 a(int i) {
        return new XW2(i, i >> 31);
    }

    public static final XW2 b(long j) {
        return new XW2((int) j, (int) (j >> 32));
    }

    public static final C9184yA0 c(BA0 ba0, float f, float f2, C8916xA0 c8916xA0, String str, C7639sQ c7639sQ, int i, int i2) {
        return d(ba0, Float.valueOf(f), Float.valueOf(f2), VJ2.a, c8916xA0, (i2 & 8) != 0 ? "FloatAnimation" : str, c7639sQ, (i & 1022) | 32768 | ((i << 3) & 458752), 0);
    }

    public static final C9184yA0 d(BA0 ba0, Number number, Number number2, UF2 uf2, C8916xA0 c8916xA0, String str, C7639sQ c7639sQ, int i, int i2) {
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = new C9184yA0(ba0, number, number2, uf2, c8916xA0);
            c7639sQ.l0(objQ);
        }
        C9184yA0 c9184yA0 = (C9184yA0) objQ;
        boolean z = true;
        boolean z2 = ((((i & 112) ^ 48) > 32 && c7639sQ.i(number)) || (i & 48) == 32) | ((((i & 896) ^ 384) > 256 && c7639sQ.i(number2)) || (i & 384) == 256);
        if ((((57344 & i) ^ 24576) <= 16384 || !c7639sQ.i(c8916xA0)) && (i & 24576) != 16384) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objQ2 = c7639sQ.Q();
        if (z3 || objQ2 == c6536oI) {
            objQ2 = new C8637w8(number, c9184yA0, number2, c8916xA0, 19);
            c7639sQ.l0(objQ2);
        }
        A03.j((InterfaceC0035Ai0) objQ2, c7639sQ);
        boolean zI = c7639sQ.i(ba0);
        Object objQ3 = c7639sQ.Q();
        if (zI || objQ3 == c6536oI) {
            objQ3 = new C1562Pa0(7, ba0, c9184yA0);
            c7639sQ.l0(objQ3);
        }
        A03.a(c9184yA0, (InterfaceC0139Bi0) objQ3, c7639sQ);
        return c9184yA0;
    }

    public static void e(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = inputStream.read(bArr);
        while (i >= 0) {
            outputStream.write(bArr, 0, i);
            i = inputStream.read(bArr);
        }
    }

    public static final InterfaceC4413gM2 f(View view) {
        return (InterfaceC4413gM2) Z42.g(Z42.k(Z42.h(view, C7091qM2.U), C7091qM2.V));
    }

    public static final byte[] g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        e(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static final BA0 h(int i, C7639sQ c7639sQ, String str) {
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = new BA0();
            c7639sQ.l0(objQ);
        }
        BA0 ba0 = (BA0) objQ;
        ba0.a(0, c7639sQ);
        return ba0;
    }

    public static final void i(View view, InterfaceC4413gM2 interfaceC4413gM2) {
        view.setTag(R.id.view_tree_view_model_store_owner, interfaceC4413gM2);
    }
}
