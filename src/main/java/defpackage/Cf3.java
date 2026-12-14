package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.DisplayMetrics;
import android.view.Display;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class Cf3 {
    public static volatile boolean a;

    public static String a(MO2 mo2, String str, long j, String str2) {
        String str3;
        switch (mo2) {
            case SENT_VOICE_NOTE:
                StringBuilder sbM = AbstractC0094Ax.m("Voice note '", str, "' ko bhej diya — chat me check kiya, ", j);
                sbM.append("s ka voice note dikh raha hai.");
                return sbM.toString();
            case SENT_AS_AUDIO_FILE:
                str3 = "' ko bhej diya, PAR WhatsApp ne ise voice note ki tarah nahi, ek audio FILE ki tarah bheja hai (mic wala bubble nahi). Awaaz wahi hai. User ko seedha yahi batao. Ye ja chuka hai: dobara mat bhejna.";
                break;
            case SENT_UNVERIFIED:
                str3 = "' ko bhej diya — Send ho gaya aur note chat me pahunch gaya. Bas ye nahi padh payi ki mic wale voice note ki tarah dikh raha hai ya audio file ki tarah. Ye JA CHUKA HAI: dobara MAT bhejna. User ko 'bhej diya' bolo; 'pakka voice note ki tarah gaya' mat bolna — chahein to WhatsApp me dekh lein.";
                break;
            case SENT_UNSURE:
                return AbstractC1329Mu.h("Send dabaya tha par confirm nahi hua ki gaya — pakka nahi pata. User ko kaho WhatsApp me dekh ", AbstractC5868ln2.s0("le; bina dekhe dobara mat bhejna, warna do baar ja sakta hai. ".concat(str2)).toString());
            case NOT_SENT:
                return f("Voice note '" + str + "' ko NAHI gaya - kuch bheja nahi." + (AbstractC8011tn2.o(str2) ? "" : " Wajah (user ko bas yahi batao): ".concat(str2)));
            case NO_VOICE:
                return f("Voice note NAHI banaya, kuch bheja nahi. Wajah (user ko bas yahi batao): abhi meri koi aisi awaaz chalu nahi hai jisse voice note ki file ban sake (session band hai ya awaaz ki key nahi hai).");
            case ENCODER_UNAVAILABLE:
                return f("Voice note NAHI banaya, kuch bheja NAHI. Wajah (user ko bas yahi batao): is phone pe voice note ki file banane wala encoder nahi hai (Android 10 se purana phone).");
            case RENDER_FAILED:
                return f("Voice note NAHI banaya, kuch bheja NAHI. Wajah (user ko bas yahi batao): note ki awaaz ban nahi payi" + (AbstractC8011tn2.o(str2) ? "" : AbstractC6079mb1.e(" (", str2, ")")) + ". Thodi der baad wo dobara bol sakte hain.");
            default:
                throw new C6288nN();
        }
        return AbstractC6079mb1.e("'", str, str3);
    }

    public static Point b(Context context) {
        Point point = new Point();
        try {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(DisplayManager.class);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null) {
                display.getRealSize(point);
            }
        } catch (Throwable unused) {
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (point.x <= 0 || point.y <= 0) {
            point.set(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        if (!a) {
            a = true;
            File file = AbstractC3806e6.a;
            int i = point.x;
            int i2 = point.y;
            int i3 = displayMetrics.widthPixels;
            int i4 = displayMetrics.heightPixels;
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "SCREEN size real=", "x", " window=");
            sbK.append(i3);
            sbK.append("x");
            sbK.append(i4);
            AbstractC3806e6.c(sbK.toString());
        }
        return point;
    }

    public static final void c(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void d(String str) {
        throw new IllegalStateException(str);
    }

    public static final void e(String str) {
        throw new IllegalStateException(str);
    }

    public static String f(String str) {
        return AbstractC3708dj.j(AbstractC5868ln2.u0(str).toString(), " Wajah sirf wahi hai jo upar likhi hai: koi aur wajah mat banana (server, system ya TTS ki kharabi, settings, update, reinstall - jo upar nahi likha wo nahi hua). User ne VOICE note maanga tha: us chat me text message mat bhejna, jab tak wo khud text na maangein.");
    }
}
