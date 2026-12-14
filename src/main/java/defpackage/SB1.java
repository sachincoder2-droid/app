package defpackage;

import android.app.Person;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class SB1 {
    public static TB1 a(Person person) {
        IconCompat iconCompat;
        CharSequence name = person.getName();
        IconCompat iconCompatA = null;
        if (person.getIcon() != null) {
            Icon icon = person.getIcon();
            PorterDuff.Mode mode = IconCompat.k;
            icon.getClass();
            int iC = AbstractC2582Yv0.c(icon);
            if (iC != 2) {
                if (iC == 4) {
                    Uri uriD = AbstractC2582Yv0.d(icon);
                    uriD.getClass();
                    String string = uriD.toString();
                    string.getClass();
                    iconCompat = new IconCompat(4);
                    iconCompat.b = string;
                } else if (iC != 6) {
                    iconCompatA = new IconCompat(-1);
                    iconCompatA.b = icon;
                } else {
                    Uri uriD2 = AbstractC2582Yv0.d(icon);
                    uriD2.getClass();
                    String string2 = uriD2.toString();
                    string2.getClass();
                    iconCompat = new IconCompat(6);
                    iconCompat.b = string2;
                }
                iconCompatA = iconCompat;
            } else {
                iconCompatA = IconCompat.a(null, AbstractC2582Yv0.b(icon), AbstractC2582Yv0.a(icon));
            }
        }
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        TB1 tb1 = new TB1();
        tb1.a = name;
        tb1.b = iconCompatA;
        tb1.c = uri;
        tb1.d = key;
        tb1.e = zIsBot;
        tb1.f = zIsImportant;
        return tb1;
    }

    public static Person b(TB1 tb1) {
        Person.Builder name = new Person.Builder().setName(tb1.a);
        Icon iconF = null;
        IconCompat iconCompat = tb1.b;
        if (iconCompat != null) {
            iconCompat.getClass();
            iconF = AbstractC2582Yv0.f(iconCompat, null);
        }
        return name.setIcon(iconF).setUri(tb1.c).setKey(tb1.d).setBot(tb1.e).setImportant(tb1.f).build();
    }
}
