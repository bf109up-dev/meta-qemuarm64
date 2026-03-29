#include <linux/module.h>
#include <linux/kernel.h>
#include <linux/init.h>

static int __init hello_init(void)
{
    pr_info("Hello Mod: Kernel module initialized.\n");
    return 0;
}

static void __exit hello_exit(void)
{
    pr_info("Hello Mod: Kernel module exited.\n");
}

module_init(hello_init);
module_exit(hello_exit);

MODULE_AUTHOR("Antigravity");
MODULE_DESCRIPTION("Simple Hello World Kernel Module");
MODULE_LICENSE("GPL v2");
