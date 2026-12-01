use std::fs;

#[derive(Debug)]
pub struct Record {
    pub id: i32,
    pub count: f64,
}

fn main() {
    // Read file + add to list
    let contents: String = fs::read_to_string("part1.txt").expect("Should have been able to read the file");
    let lines = contents.split('\n');

    // Populate list
    let mut records = Vec::new();
    for line in lines {
        let line_id: i32 = line.parse::<i32>().unwrap();
        let record = Record {
            id: line_id,
            count: 0.0,
        };
        records.push(record);
    }

    for record in records {
        println!("{:?}", record);
    }

    // Sort map by count



    // Multiply highest counts by each other
}
