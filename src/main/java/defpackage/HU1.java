package defpackage;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class HU1 extends Reader {
    public final InterfaceC2469Xt O;
    public final Charset P;
    public boolean Q;
    public InputStreamReader R;

    public HU1(InterfaceC2469Xt interfaceC2469Xt, Charset charset) {
        this.O = interfaceC2469Xt;
        this.P = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        UG2 ug2;
        this.Q = true;
        InputStreamReader inputStreamReader = this.R;
        if (inputStreamReader != null) {
            inputStreamReader.close();
            ug2 = UG2.a;
        } else {
            ug2 = null;
        }
        if (ug2 == null) {
            this.O.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        if (this.Q) {
            throw new IOException("Stream closed");
        }
        InputStreamReader inputStreamReader = this.R;
        if (inputStreamReader == null) {
            InterfaceC2469Xt interfaceC2469Xt = this.O;
            inputStreamReader = new InputStreamReader(interfaceC2469Xt.r0(), AbstractC5471kJ2.s(interfaceC2469Xt, this.P));
            this.R = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
