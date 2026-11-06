package p135P;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.MenuItem;
import p072I.InterfaceMenuItemC1012b;

/* JADX INFO: renamed from: P.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1831A {

    /* JADX INFO: renamed from: P.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static MenuItem m8848a(MenuItem menuItem, char c9, int i8) {
            return menuItem.setAlphabeticShortcut(c9, i8);
        }

        /* JADX INFO: renamed from: b */
        static MenuItem m8849b(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        /* JADX INFO: renamed from: c */
        static MenuItem m8850c(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        /* JADX INFO: renamed from: d */
        static MenuItem m8851d(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }

        /* JADX INFO: renamed from: e */
        static MenuItem m8852e(MenuItem menuItem, char c9, int i8) {
            return menuItem.setNumericShortcut(c9, i8);
        }

        /* JADX INFO: renamed from: f */
        static MenuItem m8853f(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8842a(MenuItem menuItem, char c9, int i8) {
        if (menuItem instanceof InterfaceMenuItemC1012b) {
            ((InterfaceMenuItemC1012b) menuItem).setAlphabeticShortcut(c9, i8);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m8848a(menuItem, c9, i8);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8843b(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC1012b) {
            ((InterfaceMenuItemC1012b) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m8849b(menuItem, charSequence);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m8844c(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof InterfaceMenuItemC1012b) {
            ((InterfaceMenuItemC1012b) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m8850c(menuItem, colorStateList);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m8845d(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof InterfaceMenuItemC1012b) {
            ((InterfaceMenuItemC1012b) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m8851d(menuItem, mode);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m8846e(MenuItem menuItem, char c9, int i8) {
        if (menuItem instanceof InterfaceMenuItemC1012b) {
            ((InterfaceMenuItemC1012b) menuItem).setNumericShortcut(c9, i8);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m8852e(menuItem, c9, i8);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m8847f(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof InterfaceMenuItemC1012b) {
            ((InterfaceMenuItemC1012b) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            a.m8853f(menuItem, charSequence);
        }
    }
}
