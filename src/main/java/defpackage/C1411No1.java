package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.getmaya.android.R;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: No1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1411No1 extends P63 {
    public int P;
    public TB1 Q;
    public PendingIntent R;
    public PendingIntent S;
    public PendingIntent T;

    public final C0268Co1 C(int i, int i2, int i3, PendingIntent pendingIntent) {
        Integer numValueOf = Integer.valueOf(JT.a(((C0892Io1) this.O).a, i3));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ((C0892Io1) this.O).a.getResources().getString(i2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(numValueOf.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = ((C0892Io1) this.O).a;
        PorterDuff.Mode mode = IconCompat.k;
        context.getClass();
        C0268Co1 c0268Co1A = new C0164Bo1(IconCompat.a(context.getResources(), context.getPackageName(), i), spannableStringBuilder, pendingIntent, new Bundle()).a();
        c0268Co1A.a.putBoolean("key_action_priority", true);
        return c0268Co1A;
    }

    @Override // defpackage.P63
    public final void p(Bundle bundle) {
        Bundle bundle2;
        super.p(bundle);
        bundle.putInt("android.callType", this.P);
        bundle.putBoolean("android.callIsVideo", false);
        TB1 tb1 = this.Q;
        if (tb1 != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("android.callPerson", AbstractC1204Lo1.b(SB1.b(tb1)));
            } else {
                Bundle bundle3 = new Bundle();
                bundle3.putCharSequence("name", tb1.a);
                IconCompat iconCompat = tb1.b;
                if (iconCompat != null) {
                    bundle2 = new Bundle();
                    switch (iconCompat.a) {
                        case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                            bundle2.putParcelable("obj", (Parcelable) iconCompat.b);
                            break;
                        case 0:
                        default:
                            throw new IllegalArgumentException("Invalid icon");
                        case 1:
                        case 5:
                            bundle2.putParcelable("obj", (Bitmap) iconCompat.b);
                            break;
                        case 2:
                        case 4:
                        case 6:
                            bundle2.putString("obj", (String) iconCompat.b);
                            break;
                        case 3:
                            bundle2.putByteArray("obj", (byte[]) iconCompat.b);
                            break;
                    }
                    bundle2.putInt("type", iconCompat.a);
                    bundle2.putInt("int1", iconCompat.e);
                    bundle2.putInt("int2", iconCompat.f);
                    bundle2.putString("string1", iconCompat.j);
                    ColorStateList colorStateList = iconCompat.g;
                    if (colorStateList != null) {
                        bundle2.putParcelable("tint_list", colorStateList);
                    }
                    PorterDuff.Mode mode = iconCompat.h;
                    if (mode != IconCompat.k) {
                        bundle2.putString("tint_mode", mode.name());
                    }
                } else {
                    bundle2 = null;
                }
                bundle3.putBundle("icon", bundle2);
                bundle3.putString("uri", tb1.c);
                bundle3.putString("key", tb1.d);
                bundle3.putBoolean("isBot", tb1.e);
                bundle3.putBoolean("isImportant", tb1.f);
                bundle.putParcelable("android.callPersonCompat", bundle3);
            }
        }
        bundle.putCharSequence("android.verificationText", null);
        bundle.putParcelable("android.answerIntent", this.R);
        bundle.putParcelable("android.declineIntent", this.S);
        bundle.putParcelable("android.hangUpIntent", this.T);
    }

    @Override // defpackage.P63
    public final void q(C5410k52 c5410k52) {
        Notification.CallStyle callStyleA;
        int i = Build.VERSION.SDK_INT;
        int i2 = this.P;
        TB1 tb1 = this.Q;
        Notification.Builder builder = (Notification.Builder) c5410k52.P;
        String string = null;
        if (i >= 31) {
            PendingIntent pendingIntent = this.R;
            if (i2 != 1) {
                PendingIntent pendingIntent2 = this.T;
                if (i2 == 2) {
                    tb1.getClass();
                    callStyleA = AbstractC1307Mo1.b(SB1.b(tb1), pendingIntent2);
                } else if (i2 != 3) {
                    if (Log.isLoggable("NotifCompat", 3)) {
                        String.valueOf(i2);
                    }
                    callStyleA = null;
                } else {
                    tb1.getClass();
                    callStyleA = AbstractC1307Mo1.c(SB1.b(tb1), pendingIntent2, pendingIntent);
                }
            } else {
                tb1.getClass();
                callStyleA = AbstractC1307Mo1.a(SB1.b(tb1), this.S, pendingIntent);
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(builder);
                AbstractC1307Mo1.i(callStyleA, null);
                AbstractC1307Mo1.g(callStyleA, false);
                return;
            }
            return;
        }
        builder.setContentTitle(tb1 != null ? tb1.a : null);
        Bundle bundle = ((C0892Io1) this.O).u;
        CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : ((C0892Io1) this.O).u.getCharSequence("android.text");
        if (charSequence == null) {
            if (i2 == 1) {
                string = ((C0892Io1) this.O).a.getResources().getString(R.string.call_notification_incoming_text);
            } else if (i2 == 2) {
                string = ((C0892Io1) this.O).a.getResources().getString(R.string.call_notification_ongoing_text);
            } else if (i2 == 3) {
                string = ((C0892Io1) this.O).a.getResources().getString(R.string.call_notification_screening_text);
            }
            charSequence = string;
        }
        builder.setContentText(charSequence);
        if (tb1 != null) {
            IconCompat iconCompat = tb1.b;
            if (iconCompat != null) {
                AbstractC1100Ko1.c(builder, AbstractC2582Yv0.f(iconCompat, ((C0892Io1) this.O).a));
            }
            if (i >= 28) {
                AbstractC1204Lo1.a(builder, SB1.b(tb1));
            } else {
                AbstractC0996Jo1.a(builder, tb1.c);
            }
        }
        AbstractC0996Jo1.b(builder, "call");
    }

    @Override // defpackage.P63
    public final String t() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }
}
