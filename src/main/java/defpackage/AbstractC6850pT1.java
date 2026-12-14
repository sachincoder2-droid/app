package defpackage;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

/* JADX INFO: renamed from: pT1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6850pT1 {
    public static final DateTimeFormatter a;
    public static final DateTimeFormatter b;
    public static final DateTimeFormatter c;
    public static final DateTimeFormatter d;

    static {
        Locale locale = Locale.ENGLISH;
        a = DateTimeFormatter.ofPattern("dd-MM-yyyy", locale);
        b = DateTimeFormatter.ofPattern("hh:mm a", locale);
        c = DateTimeFormatter.ofPattern("EEEE", locale);
        d = DateTimeFormatter.ofPattern("MMMM yyyy", locale);
    }
}
