package defpackage;

import java.util.Locale;

/* JADX INFO: renamed from: a52, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2734a52 {
    public static EnumC6297nP0 a(int i, String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        if ((AbstractC5868ln2.x(lowerCase, "tool", false) || AbstractC5868ln2.x(lowerCase, "function call", false)) && (AbstractC5868ln2.x(lowerCase, "support", false) || AbstractC5868ln2.x(lowerCase, "no endpoints", false) || AbstractC5868ln2.x(lowerCase, "not available", false))) {
            return EnumC6297nP0.S;
        }
        if (i == 402 && AbstractC5868ln2.x(lowerCase, "openrouter_in_flight_budget", false)) {
            return EnumC6297nP0.T;
        }
        if (i == 402 || (AbstractC5868ln2.x(lowerCase, "insufficient", false) && (AbstractC5868ln2.x(lowerCase, "balance", false) || AbstractC5868ln2.x(lowerCase, "credit", false) || AbstractC5868ln2.x(lowerCase, "quota", false)))) {
            return EnumC6297nP0.Q;
        }
        if (i == 401 || i == 403 || AbstractC5868ln2.x(lowerCase, "valid api key", false) || AbstractC5868ln2.x(lowerCase, "api_key_invalid", false)) {
            return EnumC6297nP0.P;
        }
        if (i == 404 || (AbstractC5868ln2.x(lowerCase, "model", false) && (AbstractC5868ln2.x(lowerCase, "not found", false) || AbstractC5868ln2.x(lowerCase, "does not exist", false) || AbstractC5868ln2.x(lowerCase, "invalid model", false) || AbstractC5868ln2.x(lowerCase, "not a valid model", false) || AbstractC5868ln2.x(lowerCase, "no such model", false)))) {
            return EnumC6297nP0.R;
        }
        if (i != 429) {
            return (i == 0 || i == 408 || i >= 500) ? EnumC6297nP0.X : EnumC6297nP0.a0;
        }
        if (AbstractC5868ln2.x(lowerCase, "exceeded your current quota", false) && (EnumC6297nP0.O.a(lowerCase) || AbstractC5868ln2.x(lowerCase, "perday", false))) {
            return EnumC6297nP0.V;
        }
        return L93.d(i, str) == 2 ? EnumC6297nP0.U : EnumC6297nP0.T;
    }

    public static int b(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 90) {
            return 1;
        }
        if (i == 180) {
            return 2;
        }
        if (i == 270) {
            return 3;
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("Invalid rotation: ", i));
    }

    public static Y42 c(InterfaceC0555Fi0 interfaceC0555Fi0) {
        Y42 y42 = new Y42();
        y42.R = AbstractC3162bg3.a(y42, interfaceC0555Fi0, y42);
        return y42;
    }
}
