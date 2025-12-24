class Input
{
    static keys = {};

    static handle()
    {
        document.body.addEventListener("keydown", event =>
        {
            Input.keys[event.key] = true;
        });

        document.body.addEventListener("keyup", event =>
        {
            Input.keys[event.key] = false;
        });
    }
}
export default Input;