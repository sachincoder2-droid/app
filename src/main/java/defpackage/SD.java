package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SD {
    public static final Charset a = Charset.forName("UTF-8");
    public static final Charset b;
    public static final Charset c;
    public static volatile Charset d;
    public static volatile Charset e;

    static {
        Charset.forName("UTF-16");
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        b = Charset.forName("US-ASCII");
        c = Charset.forName("ISO-8859-1");
    }
}
