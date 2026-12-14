package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class EQ1 {
    public static String a(InterfaceC1282Mi0 interfaceC1282Mi0) {
        String string = interfaceC1282Mi0.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
